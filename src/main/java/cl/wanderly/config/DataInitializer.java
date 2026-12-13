package cl.wanderly.config;
import cl.wanderly.model.*;
import cl.wanderly.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.*;
import org.springframework.security.crypto.password.PasswordEncoder;
import java.math.BigDecimal;
@Configuration @RequiredArgsConstructor
public class DataInitializer {
 private final UsuarioRepository usuarios; private final CategoriaRepository categorias; private final ProductoRepository productos; private final PasswordEncoder encoder;
 @Bean CommandLineRunner seed(){return args->{
  if(!usuarios.existsByEmailIgnoreCase("admin@wanderly.cl")){Usuario a=new Usuario();a.setNombre("Administrador Wanderly");a.setEmail("admin@wanderly.cl");a.setPassword(encoder.encode(System.getenv().getOrDefault("WANDERLY_ADMIN_PASSWORD","Admin1234!")));a.setRol(Rol.ADMIN);usuarios.save(a);}
  String[][] cats={{"Desierto y astronomía","desierto"},{"Patagonia y montaña","patagonia"},{"Cultura e historia","cultura"},{"Islas del sur","islas-sur"},{"Paquetes","paquetes"}};
  for(String[] c:cats)if(!categorias.existsBySlug(c[1])){Categoria x=new Categoria();x.setNombre(c[0]);x.setSlug(c[1]);categorias.save(x);}
  Object[][] ps={{"atacama","San Pedro de Atacama","Chile","520000","desierto",25},{"valle-sagrado","Valle Sagrado","Perú","890000","cultura",4},{"chiloe","Chiloé","Chile","410000","islas-sur",18},{"bariloche","Bariloche","Argentina","640000","patagonia",3},{"cartagena","Cartagena","Colombia","720000","cultura",12},{"torres-del-paine","Torres del Paine","Chile","950000","patagonia",2},{"paquete-explorador","Paquete Explorador","Un destino a elección","450000","paquetes",40},{"paquete-trotamundos","Paquete Trotamundos","Dos destinos combinados","780000","paquetes",9}};
  for(Object[] p:ps)if(productos.findAll().stream().noneMatch(x->x.getCodigo().equals(p[0]))){Producto x=new Producto();x.setCodigo((String)p[0]);x.setNombre((String)p[1]);x.setPais((String)p[2]);x.setPrecio(new BigDecimal((String)p[3]));x.setCategoria(categorias.findAll().stream().filter(c->c.getSlug().equals(p[4])).findFirst().orElse(null));x.setStock((Integer)p[5]);x.setResumen("Experiencia de viaje Wanderly");x.setDuracion("Consultar disponibilidad");productos.save(x);}
 };}
}
