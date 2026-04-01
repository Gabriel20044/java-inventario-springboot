package pe.edu.cibertec.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import pe.edu.cibertec.model.Rol;

public interface RolRepository 
	extends JpaRepository<Rol, Integer> {
	/*
	@Query(value = "Select * from rol where idusuario = :idusuario",
			nativeQuery = true)
	List<Rol> getRolByIdUsuario(@Param("idusuario") Integer idusuario);
	*/

}
