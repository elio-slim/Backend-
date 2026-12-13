package cl.wanderly.service;
import cl.wanderly.dto.ApiDtos.*;
import cl.wanderly.model.*;
import cl.wanderly.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import java.util.List;
@Service @RequiredArgsConstructor
public class CatalogoService {
 private final ProductoRepository productos; private final CategoriaRepository categorias;
 public List<Producto> productos(){return productos.findByActivoTrue();}
 public List<Producto> todosProductos(){return productos.findAll();}
 public Producto producto(Long id){return productos.findById(id).orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND,"Producto no encontrado"));}
 public Producto crearProducto(ProductoRequest r){Producto p=new Producto();actualizar(p,r);return productos.save(p);}
 public Producto actualizarProducto(Long id,ProductoRequest r){Producto p=producto(id);actualizar(p,r);return productos.save(p);}
 private void actualizar(Producto p,ProductoRequest r){p.setCodigo(r.codigo());p.setNombre(r.nombre());p.setTipo(r.tipo()==null?"Destino":r.tipo());p.setPais(r.pais());p.setPrecio(r.precio());p.setImagen(r.imagen());p.setResumen(r.resumen());p.setDuracion(r.duracion());p.setStock(r.stock());p.setActivo(r.activo()==null||r.activo());p.setCategoria(r.categoriaId()==null?null:categorias.findById(r.categoriaId()).orElseThrow(()->new ResponseStatusException(HttpStatus.BAD_REQUEST,"Categoría inexistente")));}
 public void eliminarProducto(Long id){productos.delete(producto(id));}
 public List<Categoria> categorias(){return categorias.findAll();}
 public Categoria categoria(Long id){return categorias.findById(id).orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND,"Categoría no encontrada"));}
 public Categoria crearCategoria(CategoriaRequest r){if(categorias.existsBySlug(r.slug()))throw new ResponseStatusException(HttpStatus.CONFLICT,"Slug ya existe");Categoria c=new Categoria();set(c,r);return categorias.save(c);}
 public Categoria actualizarCategoria(Long id,CategoriaRequest r){Categoria c=categoria(id);set(c,r);return categorias.save(c);}
 private void set(Categoria c,CategoriaRequest r){c.setNombre(r.nombre());c.setSlug(r.slug());c.setDescripcion(r.descripcion());}
 public void eliminarCategoria(Long id){categorias.delete(categoria(id));}
}
