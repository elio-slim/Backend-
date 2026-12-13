package cl.wanderly.model;
import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;
@Entity @Table(name="usuarios", uniqueConstraints=@UniqueConstraint(columnNames="email"))
@Getter @Setter @NoArgsConstructor
public class Usuario {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @Column(nullable=false,length=100) private String nombre;
 @Column(nullable=false,length=160,unique=true) private String email;
 @Column(nullable=false) private String password;
 @Enumerated(EnumType.STRING) @Column(nullable=false,length=20) private Rol rol=Rol.CLIENTE;
 @Column(nullable=false) private boolean activo=true;
 @Column(nullable=false) private long refreshTokenVersion=0L;
 private LocalDateTime creadoEn=LocalDateTime.now();
}
