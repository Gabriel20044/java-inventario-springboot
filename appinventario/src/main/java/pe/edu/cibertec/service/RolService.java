package pe.edu.cibertec.service;

import java.util.List;

import org.springframework.stereotype.Service;

import pe.edu.cibertec.model.Rol;
import pe.edu.cibertec.repository.RolRepository;

@Service
public class RolService {
	
	private final RolRepository rolRepository;

	public RolService(RolRepository rolRepository) {
		this.rolRepository = rolRepository;
	}
	
	public List<Rol> obtenerRoles(){
		return rolRepository.findAll();
	}

}
