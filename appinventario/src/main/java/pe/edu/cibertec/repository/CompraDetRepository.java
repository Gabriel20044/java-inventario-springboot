package pe.edu.cibertec.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import pe.edu.cibertec.model.CompraDet;

@Repository
public interface CompraDetRepository extends JpaRepository<CompraDet, Integer> {
}
