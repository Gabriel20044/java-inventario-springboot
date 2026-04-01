package pe.edu.cibertec.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import pe.edu.cibertec.model.Usuario;

public interface UsuarioRepository extends JpaRepository<Usuario, Integer> {
	
	//select * from usuario where nomusuario = ? and nombre = ?
	
	Usuario findByNomusuario(String nomusuario);

}
