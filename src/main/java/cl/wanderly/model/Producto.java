package cl.wanderly.model;
import jakarta.persistence.*;
import lombok.*;
import java.math.BigDecimal;
@Entity @Table(name="productos", uniqueConstraints=@UniqueConstraint(columnNames="codigo"))
@Getter @Setter @NoArgsConstructor
public class Producto {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @Column(nullable=false,unique=true,length=80) private String codigo;
 @Column(nullable=false,length=160) private String nombre;
 @Column(nullable=false,length=30) private String tipo="Destino";
 @Column(length=100) private String pais;
 @Column(nullable=false,precision=12,scale=2) private BigDecimal precio;
 @Column(length=500) private String imagen;
 @Column(length=1000) private String resumen;
 @Column(length=120) private String duracion;
 @Column(nullable=false) private Integer stock=0;
 @Column(nullable=false) private boolean activo=true;
 @ManyToOne(fetch=FetchType.EAGER) @JoinColumn(name="categoria_id") private Categoria categoria;
}
