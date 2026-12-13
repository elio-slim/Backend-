package cl.wanderly.service;
import cl.wanderly.repository.UsuarioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.*;
import org.springframework.stereotype.Service;
import java.util.List;
@Service @RequiredArgsConstructor
public class UsuarioDetailsService implements UserDetailsService {
 private final UsuarioRepository repo;
 @Override public UserDetails loadUserByUsername(String email)throws UsernameNotFoundException{
  var u=repo.findByEmailIgnoreCase(email).orElseThrow(()->new UsernameNotFoundException("Usuario no encontrado"));
  return User.withUsername(u.getEmail()).password(u.getPassword()).authorities("ROLE_"+u.getRol().name()).disabled(!u.isActivo()).build();
 }
}
