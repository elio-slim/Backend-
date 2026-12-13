package cl.wanderly.security;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.*;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.security.web.authentication.HttpStatusEntryPoint;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.*;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.web.cors.*;
import java.util.*;
@Configuration @EnableMethodSecurity @RequiredArgsConstructor
public class SecurityConfig {
 private final JwtAuthFilter jwtFilter;
 @Value("${app.cors.allowed-origins}") private String origins;
 @Bean SecurityFilterChain filterChain(HttpSecurity http)throws Exception {
  return http.csrf(c->c.disable()).cors(c->c.configurationSource(corsSource()))
   .sessionManagement(s->s.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
   .exceptionHandling(e->e.authenticationEntryPoint(new HttpStatusEntryPoint(HttpStatus.UNAUTHORIZED)))
   .authorizeHttpRequests(a->a
    .requestMatchers("/api/v1/auth/register","/api/v1/auth/login","/api/v1/auth/refresh","/v3/api-docs/**","/swagger-ui/**","/swagger-ui.html","/h2-console/**").permitAll()
    .requestMatchers(HttpMethod.GET,"/api/v1/productos/admin").hasAnyRole("ADMIN","VENDEDOR")
    .requestMatchers(HttpMethod.GET,"/api/v1/productos","/api/v1/productos/{id}","/api/v1/categorias","/api/v1/categorias/{id}").permitAll()
    .requestMatchers(HttpMethod.GET,"/api/v1/ordenes/**").authenticated()
    .requestMatchers(HttpMethod.POST,"/api/v1/ordenes").hasAnyRole("ADMIN","CLIENTE","USER")
    .requestMatchers(HttpMethod.PUT,"/api/v1/ordenes/**").hasRole("ADMIN")
    .requestMatchers(HttpMethod.DELETE,"/api/v1/ordenes/**").hasRole("ADMIN")
    .requestMatchers("/api/v1/usuarios/**","/api/v1/categorias/**","/api/v1/productos/**").hasRole("ADMIN")
    .requestMatchers("/api/v1/ordenes/**","/api/v1/auth/me").authenticated().anyRequest().authenticated())
   .headers(h->h.frameOptions(f->f.sameOrigin()))
   .addFilterBefore(jwtFilter,UsernamePasswordAuthenticationFilter.class).build();
 }
 @Bean CorsConfigurationSource corsSource(){CorsConfiguration c=new CorsConfiguration();c.setAllowedOrigins(Arrays.asList(origins.split(",")));c.setAllowedMethods(List.of("GET","POST","PUT","DELETE","OPTIONS"));c.setAllowedHeaders(List.of("Authorization","Content-Type"));c.setExposedHeaders(List.of("Authorization"));UrlBasedCorsConfigurationSource s=new UrlBasedCorsConfigurationSource();s.registerCorsConfiguration("/**",c);return s;}
 @Bean PasswordEncoder passwordEncoder(){return new BCryptPasswordEncoder();}
 @Bean AuthenticationManager authenticationManager(AuthenticationConfiguration c)throws Exception{return c.getAuthenticationManager();}
}
