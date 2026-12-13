package cl.wanderly.model;
import jakarta.persistence.*;
import lombok.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.*;
@Entity @Table(name="boleta")
@Getter @Setter @NoArgsConstructor
public class Orden {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @Column(nullable=false,unique=true,length=30) private String numero;
 @ManyToOne(fetch=FetchType.EAGER,optional=false) @JoinColumn(name="usuario_id") private Usuario usuario;
 @Column(nullable=false) private LocalDateTime fecha=LocalDateTime.now();
 @Column(nullable=false,length=30) private String estado="PENDIENTE";
 @Column(nullable=false,precision=12,scale=2) private BigDecimal total=BigDecimal.ZERO;
 @Column(length=200) private String direccion;
 @Column(length=100) private String comuna;
 @Column(length=100) private String region;
 @OneToMany(mappedBy="orden",cascade=CascadeType.ALL,orphanRemoval=true,fetch=FetchType.EAGER)
 private List<DetalleOrden> detalles=new ArrayList<>();
}
