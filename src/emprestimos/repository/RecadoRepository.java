package emprestimos.repository;


import com.projeto.emprestimos.model.Recado;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RecadoRepository extends JpaRepository<Recado, Long> {
}