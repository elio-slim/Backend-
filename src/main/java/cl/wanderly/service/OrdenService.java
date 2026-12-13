package cl.wanderly.service;
import cl.wanderly.dto.ApiDtos.*;
import cl.wanderly.model.*;
import cl.wanderly.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;
@Service @RequiredArgsConstructor
public class OrdenService {
 private final OrdenRepository ordenes; private final UsuarioRepository usuarios; private final ProductoRepository productos;
 public List<OrdenResponse> listar(String email,boolean admin){Usuario u=usuarios.findByEmailIgnoreCase(email).orElseThrow();return (admin || u.getRol()==Rol.VENDEDOR ? ordenes.findAll() : ordenes.findByUsuarioIdOrderByFechaDesc(u.getId())).stream().map(this::map).toList();}
 public OrdenResponse obtener(Long id,String email,boolean admin){Orden o=ordenes.findById(id).orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND,"Orden no encontrada"));if(!admin&&usuarios.findByEmailIgnoreCase(email).orElseThrow().getRol()!=Rol.VENDEDOR&&!o.getUsuario().getEmail().equalsIgnoreCase(email))throw new ResponseStatusException(HttpStatus.FORBIDDEN,"No puedes consultar esta orden");return map(o);}
 @Transactional public OrdenResponse crear(OrdenRequest r,String email){
  Usuario u=usuarios.findByEmailIgnoreCase(email).orElseThrow();Orden o=new Orden();o.setUsuario(u);o.setFecha(LocalDateTime.now());o.setNumero("WDL-"+System.currentTimeMillis());o.setDireccion(r.direccion());o.setComuna(r.comuna());o.setRegion(r.region());BigDecimal total=BigDecimal.ZERO;
  for(ItemOrdenRequest item:r.items()){Producto p=productos.findById(item.productoId()).orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND,"Producto "+item.productoId()+" no encontrado"));if(!p.isActivo())throw new ResponseStatusException(HttpStatus.BAD_REQUEST,"Producto no disponible: "+p.getNombre());if(p.getStock()<item.cantidad())throw new ResponseStatusException(HttpStatus.CONFLICT,"Stock insuficiente para "+p.getNombre());p.setStock(p.getStock()-item.cantidad());BigDecimal sub=p.getPrecio().multiply(BigDecimal.valueOf(item.cantidad()));DetalleOrden d=new DetalleOrden();d.setOrden(o);d.setProducto(p);d.setCantidad(item.cantidad());d.setPrecioUnitario(p.getPrecio());d.setSubtotal(sub);o.getDetalles().add(d);total=total.add(sub);}
  o.setTotal(total);o.setEstado("PENDIENTE");return map(ordenes.save(o));
 }

 @Transactional public OrdenResponse actualizarEstado(Long id, String estadoSolicitado){
  Orden o=ordenes.findById(id).orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND,"Orden no encontrada"));
  String estado=estadoSolicitado.trim().toUpperCase(Locale.ROOT);
  Set<String> permitidos=Set.of("PENDIENTE","CONFIRMADA","EN_PREPARACION","COMPLETADA","CANCELADA");
  if(!permitidos.contains(estado)) throw new ResponseStatusException(HttpStatus.BAD_REQUEST,"Estado no válido. Usa: "+String.join(", ",permitidos));
  if("CANCELADA".equals(o.getEstado()) && !"CANCELADA".equals(estado)) throw new ResponseStatusException(HttpStatus.CONFLICT,"Una orden cancelada no puede reactivarse; crea una nueva orden");
  if(!"CANCELADA".equals(o.getEstado()) && "CANCELADA".equals(estado)){
   for(DetalleOrden d:o.getDetalles()){
    Producto p=d.getProducto(); p.setStock(p.getStock()+d.getCantidad());
   }
  }
  o.setEstado(estado);
  return map(ordenes.save(o));
 }
 @Transactional public void eliminar(Long id){
  Orden o=ordenes.findById(id).orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND,"Orden no encontrada"));
  if(!"CANCELADA".equals(o.getEstado())){
   for(DetalleOrden d:o.getDetalles()){
    Producto p=d.getProducto(); p.setStock(p.getStock()+d.getCantidad());
   }
  }
  ordenes.delete(o);
 }
 private OrdenResponse map(Orden o){var ds=o.getDetalles().stream().map(d->new DetalleResponse(d.getProducto().getId(),d.getProducto().getNombre(),d.getCantidad(),d.getPrecioUnitario(),d.getSubtotal())).toList();return new OrdenResponse(o.getId(),o.getNumero(),o.getFecha().format(DateTimeFormatter.ISO_LOCAL_DATE_TIME),o.getEstado(),o.getTotal(),o.getUsuario().getEmail(),ds);}
}
