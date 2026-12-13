package cl.wanderly.security;
import io.jsonwebtoken.*;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.util.Date;
@Component
public class JwtUtil {
 private final SecretKey key; private final long expiration;
 private static final long REFRESH_EXPIRATION_MS = 7L * 24 * 60 * 60 * 1000;
 public JwtUtil(@Value("${app.jwt.secret}") String secret,@Value("${app.jwt.expiration-ms}") long expiration){
  if(secret.getBytes(StandardCharsets.UTF_8).length<32) throw new IllegalArgumentException("JWT secret debe tener al menos 32 bytes");
  this.key=Keys.hmacShaKeyFor(secret.getBytes(StandardCharsets.UTF_8)); this.expiration=expiration;
 }
 public String generar(String email,String rol){return crear(email,rol,"access",expiration);}
 public String generarRefresh(String email,String rol,long version){Date now=new Date();return Jwts.builder().subject(email).claim("rol",rol).claim("tipo","refresh").claim("version",version).issuedAt(now).expiration(new Date(now.getTime()+REFRESH_EXPIRATION_MS)).signWith(key).compact();}
 private String crear(String email,String rol,String tipo,long duracion){Date now=new Date();return Jwts.builder().subject(email).claim("rol",rol).claim("tipo",tipo).issuedAt(now).expiration(new Date(now.getTime()+duracion)).signWith(key).compact();}
 private Claims claims(String token){return Jwts.parser().verifyWith(key).build().parseSignedClaims(token).getPayload();}
 public String extraerEmail(String token){return claims(token).getSubject();}
 public boolean validarAccess(String token){try{return "access".equals(claims(token).get("tipo",String.class));}catch(JwtException|IllegalArgumentException e){return false;}}
 public boolean validarRefresh(String token,long version){try{Claims c=claims(token);return "refresh".equals(c.get("tipo",String.class)) && c.get("version",Number.class).longValue()==version;}catch(JwtException|IllegalArgumentException|NullPointerException e){return false;}}
}
