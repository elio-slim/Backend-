package cl.wanderly.controller;
import cl.wanderly.dto.ApiDtos.*;
import cl.wanderly.service.OrdenService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController @RequestMapping("/api/v1/ordenes") @RequiredArgsConstructor
public class OrdenController {
 private final OrdenService s;
 private boolean admin(Authentication a){return a.getAuthorities().stream().map(GrantedAuthority::getAuthority).anyMatch(authority -> authority.equals("ROLE_ADMIN") || authority.equals("ROLE_VENDEDOR"));}
 @GetMapping public List<OrdenResponse> all(Authentication a){return s.listar(a.getName(),admin(a));}
 @PostMapping public OrdenResponse create(@Valid @RequestBody OrdenRequest r,Authentication a){return s.crear(r,a.getName());}
 @GetMapping("/{id}") public OrdenResponse one(@PathVariable Long id,Authentication a){return s.obtener(id,a.getName(),admin(a));}
 @PutMapping("/{id}") @org.springframework.security.access.prepost.PreAuthorize("hasRole('ADMIN')")
 public OrdenResponse update(@PathVariable Long id,@Valid @RequestBody OrdenEstadoRequest r){return s.actualizarEstado(id,r.estado());}
 @DeleteMapping("/{id}") @org.springframework.security.access.prepost.PreAuthorize("hasRole('ADMIN')")
 public void delete(@PathVariable Long id){s.eliminar(id);}
}
