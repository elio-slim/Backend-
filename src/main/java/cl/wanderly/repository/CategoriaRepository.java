package cl.wanderly.repository;
import cl.wanderly.model.Categoria;
import org.springframework.data.jpa.repository.JpaRepository;
public interface CategoriaRepository extends JpaRepository<Categoria,Long> { boolean existsBySlug(String slug); }
