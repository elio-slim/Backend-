package cl.wanderly.security;
import cl.wanderly.repository.UsuarioRepository;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;
import java.io.IOException;
import java.util.List;
@Component @RequiredArgsConstructor
public class JwtAuthFilter extends OncePerRequestFilter {
 private final JwtUtil jwt; private final UsuarioRepository usuarios;
 @Override protected void doFilterInternal(HttpServletRequest req,HttpServletResponse res,FilterChain chain)throws ServletException,IOException{
  String h=req.getHeader("Authorization");
  if(h!=null&&h.startsWith("Bearer ")&&SecurityContextHolder.getContext().getAuthentication()==null){
   String token=h.substring(7);
   if(jwt.validarAccess(token)){try{var u=usuarios.findByEmailIgnoreCase(jwt.extraerEmail(token)).orElse(null);
    if(u!=null&&u.isActivo()){var auth=new UsernamePasswordAuthenticationToken(u.getEmail(),null,List.of(new SimpleGrantedAuthority("ROLE_"+u.getRol().name())));SecurityContextHolder.getContext().setAuthentication(auth);}
   }catch(Exception ignored){}}
  }
  chain.doFilter(req,res);
 }
}
