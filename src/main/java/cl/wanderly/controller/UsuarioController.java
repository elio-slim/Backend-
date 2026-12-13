package cl.wanderly.controller;
import cl.wanderly.dto.ApiDtos.UsuarioResponse;
import cl.wanderly.model.*;
import cl.wanderly.repository.UsuarioRepository;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import java.util.List;
@RestController @RequestMapping("/api/v1/usuarios") @RequiredArgsConstructor
public class UsuarioController {
 private final UsuarioRepository repo; private final PasswordEncoder encoder;
 public record UsuarioAdminRequest(@NotBlank String nombre,@NotBlank @Email String email,String password,@NotNull Rol rol,Boolean activo){}
 @GetMapping public List<UsuarioResponse> all(){return repo.findAll().stream().map(cl.wanderly.service.AuthService::map).toList();}
 @GetMapping("/{id}") public UsuarioResponse one(@PathVariable Long id){return cl.wanderly.service.AuthService.map(get(id));}
 @PostMapping public UsuarioResponse create(@Valid @RequestBody UsuarioAdminRequest r){if(r.password()==null||r.password().isBlank()||r.password().length()<8)throw new ResponseStatusException(HttpStatus.BAD_REQUEST,"La contraseña debe tener al menos 8 caracteres");if(repo.existsByEmailIgnoreCase(r.email()))throw new ResponseStatusException(HttpStatus.CONFLICT,"Email ya existe");Usuario u=new Usuario();u.setNombre(r.nombre().trim());u.setEmail(r.email().trim().toLowerCase());u.setPassword(encoder.encode(r.password()));u.setRol(r.rol());u.setActivo(r.activo()==null||r.activo());return cl.wanderly.service.AuthService.map(repo.save(u));}
 @PutMapping("/{id}") public UsuarioResponse update(@PathVariable Long id,@Valid @RequestBody UsuarioAdminRequest r,Authentication a){Usuario u=get(id);if(u.getEmail().equalsIgnoreCase(a.getName())&&(r.rol()!=Rol.ADMIN||Boolean.FALSE.equals(r.activo())))throw new ResponseStatusException(HttpStatus.CONFLICT,"No puedes quitarte el rol de administrador ni desactivar tu propia cuenta");if(repo.findByEmailIgnoreCase(r.email()).filter(otro->!otro.getId().equals(id)).isPresent())throw new ResponseStatusException(HttpStatus.CONFLICT,"Email ya existe");u.setNombre(r.nombre().trim());u.setEmail(r.email().trim().toLowerCase());u.setRol(r.rol());if(r.password()!=null&&!r.password().isBlank()){if(r.password().length()<8||r.password().length()>72)throw new ResponseStatusException(HttpStatus.BAD_REQUEST,"La contraseña debe tener entre 8 y 72 caracteres");u.setPassword(encoder.encode(r.password()));}if(r.activo()!=null)u.setActivo(r.activo());return cl.wanderly.service.AuthService.map(repo.save(u));}
 @DeleteMapping("/{id}") public void delete(@PathVariable Long id,Authentication a){Usuario u=get(id);if(u.getEmail().equalsIgnoreCase(a.getName()))throw new ResponseStatusException(HttpStatus.CONFLICT,"No puedes eliminar tu propia cuenta");repo.delete(u);}
 private Usuario get(Long id){return repo.findById(id).orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND,"Usuario no encontrado"));}
}
