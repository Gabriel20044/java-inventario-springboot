package pe.edu.cibertec.service;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import pe.edu.cibertec.dto.RegistroUsuarioDto;
import pe.edu.cibertec.model.Rol;
import pe.edu.cibertec.model.Usuario;
import pe.edu.cibertec.repository.RolRepository;
import pe.edu.cibertec.repository.UsuarioRepository;

@Service
public class UsuarioService {
	
	private final UsuarioRepository usuarioRepository;
	private final RolRepository rolRepository;
	
	public UsuarioService(UsuarioRepository usuarioRepository, RolRepository rolRepository) {
		this.usuarioRepository = usuarioRepository;
		this.rolRepository = rolRepository;
	}

	public List<Usuario> obtenerUsuarios(){
		return usuarioRepository.findAll();
	}
	
	public Usuario obtenerUsuarioPorId(Integer id) {
		return usuarioRepository.findById(id).orElse(null);
	}
	
	public Usuario obtenerUsuarioPorNombre(String nomusuario) {
		return usuarioRepository.findByNomusuario(nomusuario);
	}
	
    public RegistroUsuarioDto obtenerParaEdicion(Integer id) {
        return obtenerUsuarioDto(id);
    }


    @Transactional
    public void actualizarUsuario(RegistroUsuarioDto dto) {
        Usuario usuario = usuarioRepository.findById(dto.getIdusuario())
            .orElseThrow(() -> new RuntimeException("Usuario no encontrado con ID: " + dto.getIdusuario()));


        usuario.setNomusuario(dto.getNomusuario());
        usuario.setNombres(dto.getNombres());
        usuario.setApellidos(dto.getApellidos());
        usuario.setEmail(dto.getEmail());
        usuario.setActivo(dto.getActivo());


        usuario.getRoles().clear();
        if (dto.getRolesSeleccionados() != null && !dto.getRolesSeleccionados().isEmpty()) {
            List<Rol> roles = rolRepository.findAllById(new ArrayList<>(dto.getRolesSeleccionados()));
            usuario.getRoles().addAll(roles);
        }

        usuarioRepository.save(usuario);
    }
	
	public void registrarUsuario(RegistroUsuarioDto dto) {
		Usuario usuario;
		if(dto.getIdusuario() != null) {
			usuario = obtenerUsuarioPorId(dto.getIdusuario());
			usuario.setActivo(dto.getActivo());
		}else {
			BCryptPasswordEncoder bcrypt = new 
					BCryptPasswordEncoder();
			usuario = new Usuario();
			usuario.setNomusuario(dto.getNomusuario());
			usuario.setPassword(bcrypt.encode("123456"));
			usuario.setActivo(true);
		}
		usuario.setNombres(dto.getNombres());
		usuario.setApellidos(dto.getApellidos());
		usuario.setEmail(dto.getEmail());
		Set<Rol> roles = new HashSet<>();
		if(dto.getRolesSeleccionados() != null) {
			for(Integer id : dto.getRolesSeleccionados()) {
				roles.add(rolRepository.findById(id)
						.orElse(null));
			}
		}
		usuario.setRoles(roles);
		usuarioRepository.save(usuario);
	}
	
	public RegistroUsuarioDto obtenerUsuarioDto(
			Integer idUsuario) {
		Usuario usuario = obtenerUsuarioPorId(idUsuario);
		if(usuario != null) {
			RegistroUsuarioDto dto = new RegistroUsuarioDto();
			dto.setIdusuario(usuario.getIdusuario());
			dto.setNombres(usuario.getNombres());
			dto.setNomusuario(usuario.getNomusuario());
			dto.setApellidos(usuario.getApellidos());
			dto.setEmail(usuario.getEmail());
			dto.setActivo(usuario.getActivo());
			Set<Integer> roles = usuario.getRoles()
					.stream().map(Rol::getIdrol)
					.collect(Collectors.toSet());
			dto.setRolesSeleccionados(roles);
			return dto;
		}
		return null;
	}

}
