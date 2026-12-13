package cl.wanderly.model;
import jakarta.persistence.*;
import lombok.*;
@Entity @Table(name="categorias", uniqueConstraints=@UniqueConstraint(columnNames="slug"))
@Getter @Setter @NoArgsConstructor
public class Categoria {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @Column(nullable=false,length=100) private String nombre;
 @Column(nullable=false,unique=true,length=120) private String slug;
 @Column(length=1000) private String descripcion;
}
