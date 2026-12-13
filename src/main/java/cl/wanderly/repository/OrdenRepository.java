package cl.wanderly.repository;
import cl.wanderly.model.Orden;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;
public interface OrdenRepository extends JpaRepository<Orden,Long> { List<Orden> findByUsuarioIdOrderByFechaDesc(Long id); Optional<Orden> findByIdAndUsuarioId(Long id,Long usuarioId); }
