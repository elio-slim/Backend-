package cl.wanderly.controller;
import cl.wanderly.dto.ApiDtos.CategoriaRequest;
import cl.wanderly.model.Categoria;
import cl.wanderly.service.CatalogoService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController @RequestMapping("/api/v1/categorias") @RequiredArgsConstructor
public class CategoriaController {
 private final CatalogoService s;
 @GetMapping public List<Categoria> all(){return s.categorias();}
 @GetMapping("/{id}") public Categoria one(@PathVariable Long id){return s.categoria(id);}
 @PostMapping public Categoria create(@Valid @RequestBody CategoriaRequest r){return s.crearCategoria(r);}
 @PutMapping("/{id}") public Categoria update(@PathVariable Long id,@Valid @RequestBody CategoriaRequest r){return s.actualizarCategoria(id,r);}
 @DeleteMapping("/{id}") public void delete(@PathVariable Long id){s.eliminarCategoria(id);}
}
