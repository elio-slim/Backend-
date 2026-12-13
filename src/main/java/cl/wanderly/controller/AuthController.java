package cl.wanderly.controller;
import cl.wanderly.dto.ApiDtos.*;
import cl.wanderly.service.AuthService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
@RestController @RequestMapping("/api/v1/auth") @RequiredArgsConstructor
public class AuthController {
 private final AuthService service;
 @PostMapping("/register") public AuthResponse register(@Valid @RequestBody RegistroRequest r){return service.registrar(r);}
 @PostMapping("/login") public AuthResponse login(@Valid @RequestBody LoginRequest r){return service.login(r);}
 @PostMapping("/refresh") public AuthResponse refresh(@Valid @RequestBody RefreshRequest r){return service.renovar(r.refreshToken());}
 @GetMapping("/me") public UsuarioResponse me(Authentication a){return service.me(a.getName());}
}
