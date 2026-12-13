package cl.wanderly.controller;
import cl.wanderly.dto.ApiDtos.ProductoRequest;
import cl.wanderly.model.Producto;
import cl.wanderly.service.CatalogoService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController @RequestMapping("/api/v1/productos") @RequiredArgsConstructor
public class ProductoController {
 private final CatalogoService s;
 @GetMapping public List<Producto> all(){return s.productos();}
 @GetMapping("/admin") @org.springframework.security.access.prepost.PreAuthorize("hasAnyRole('ADMIN','VENDEDOR')") public List<Producto> allAdmin(){return s.todosProductos();}
 @GetMapping("/{id}") public Producto one(@PathVariable Long id){return s.producto(id);}
 @PostMapping public Producto create(@Valid @RequestBody ProductoRequest r){return s.crearProducto(r);}
 @PutMapping("/{id}") public Producto update(@PathVariable Long id,@Valid @RequestBody ProductoRequest r){return s.actualizarProducto(id,r);}
 @DeleteMapping("/{id}") public void delete(@PathVariable Long id){s.eliminarProducto(id);}
}
