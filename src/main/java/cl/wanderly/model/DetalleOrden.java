package cl.wanderly.model;
import jakarta.persistence.*;
import lombok.*;
import java.math.BigDecimal;
@Entity @Table(name="detalle_boleta")
@Getter @Setter @NoArgsConstructor
public class DetalleOrden {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @ManyToOne(fetch=FetchType.LAZY,optional=false) @JoinColumn(name="orden_id") private Orden orden;
 @ManyToOne(fetch=FetchType.EAGER,optional=false) @JoinColumn(name="producto_id") private Producto producto;
 @Column(nullable=false) private Integer cantidad;
 @Column(nullable=false,precision=12,scale=2) private BigDecimal precioUnitario;
 @Column(nullable=false,precision=12,scale=2) private BigDecimal subtotal;
}
