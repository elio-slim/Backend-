package cl.wanderly.dto;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;
import java.util.List;
public final class ApiDtos {
 private ApiDtos(){}
 public record RegistroRequest(@NotBlank @Size(max=100) String nombre,@NotBlank @Email @Size(max=160) String email,@NotBlank @Size(min=8,max=72) String password){}
 public record LoginRequest(@NotBlank @Email String email,@NotBlank String password){}
 public record AuthResponse(String accessToken,String refreshToken,String tokenType,UsuarioResponse usuario){}
 public record RefreshRequest(@NotBlank String refreshToken){}
 public record UsuarioResponse(Long id,String nombre,String email,String rol,boolean activo){}
 public record CategoriaRequest(@NotBlank String nombre,@NotBlank String slug,String descripcion){}
 public record ProductoRequest(@NotBlank String codigo,@NotBlank String nombre,String tipo,String pais,@NotNull @DecimalMin("0.01") BigDecimal precio,String imagen,String resumen,String duracion,@NotNull @Min(0) Integer stock,Long categoriaId,Boolean activo){}
 public record ItemOrdenRequest(@NotNull Long productoId,@NotNull @Min(1) Integer cantidad){}
 public record OrdenRequest(@NotEmpty List<ItemOrdenRequest> items,String direccion,String comuna,String region){}
 public record OrdenEstadoRequest(@NotBlank @Size(max=30) String estado){}
 public record DetalleResponse(Long productoId,String producto,Integer cantidad,BigDecimal precioUnitario,BigDecimal subtotal){}
 public record OrdenResponse(Long id,String numero,String fecha,String estado,BigDecimal total,String email,List<DetalleResponse> detalles){}
}
