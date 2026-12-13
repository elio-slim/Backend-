package cl.wanderly.service;
import cl.wanderly.dto.ApiDtos.*;
import cl.wanderly.model.*;
import cl.wanderly.repository.UsuarioRepository;
import cl.wanderly.security.JwtUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.security.authentication.*;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
@Service @RequiredArgsConstructor
public class AuthService {
 private final UsuarioRepository usuarios; private final PasswordEncoder encoder; private final AuthenticationManager auth; private final JwtUtil jwt;
 public AuthResponse registrar(RegistroRequest r){
  if(usuarios.existsByEmailIgnoreCase(r.email()))throw new ResponseStatusException(HttpStatus.CONFLICT,"El correo ya está registrado");
  Usuario u=new Usuario();u.setNombre(r.nombre().trim());u.setEmail(r.email().trim().toLowerCase());u.setPassword(encoder.encode(r.password()));u.setRol(Rol.CLIENTE);usuarios.save(u);return response(u);
 }
 public AuthResponse login(LoginRequest r){auth.authenticate(new UsernamePasswordAuthenticationToken(r.email(),r.password()));Usuario u=usuarios.findByEmailIgnoreCase(r.email()).orElseThrow();return response(u);}
 public AuthResponse renovar(String refreshToken){
  String email;
  try { email=jwt.extraerEmail(refreshToken); } catch (RuntimeException ex) { throw new ResponseStatusException(HttpStatus.UNAUTHORIZED,"Refresh token inválido o expirado"); }
  Usuario u=usuarios.findByEmailIgnoreCase(email).orElseThrow(()->new ResponseStatusException(HttpStatus.UNAUTHORIZED,"Usuario no encontrado"));
  if(!u.isActivo() || !jwt.validarRefresh(refreshToken,u.getRefreshTokenVersion())) throw new ResponseStatusException(HttpStatus.UNAUTHORIZED,"Refresh token inválido, revocado o expirado");
  return response(u);
 }
 public UsuarioResponse me(String email){return map(usuarios.findByEmailIgnoreCase(email).orElseThrow());}
 public AuthResponse response(Usuario u){u.setRefreshTokenVersion(u.getRefreshTokenVersion()+1);usuarios.save(u);return new AuthResponse(jwt.generar(u.getEmail(),u.getRol().name()),jwt.generarRefresh(u.getEmail(),u.getRol().name(),u.getRefreshTokenVersion()),"Bearer",map(u));}
 public static UsuarioResponse map(Usuario u){return new UsuarioResponse(u.getId(),u.getNombre(),u.getEmail(),u.getRol().name(),u.isActivo());}
}
