package pe.edu.cibertec.service;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import pe.edu.cibertec.dto.UsuarioSeguridadDto;
import pe.edu.cibertec.model.Rol;
import pe.edu.cibertec.model.Usuario;

@Service
public class UsuarioDetalleService 
	implements UserDetailsService {
	
	private final UsuarioService usuarioService;
	
	public UsuarioDetalleService(UsuarioService usuarioService) {
		this.usuarioService = usuarioService;
	}
	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
		Usuario usuario = usuarioService
				.obtenerUsuarioPorNombre(username);		
		return getUsuario(usuario,getAuthorities(usuario.getRoles()));
	}
	
	private List<GrantedAuthority> getAuthorities(Set<Rol> roles){
		Set<GrantedAuthority> authorities = new HashSet<>();
		for(Rol rol : roles) {
			authorities.add(new SimpleGrantedAuthority(rol.getNomrol()));
		}
		return new ArrayList<>(authorities);
	}
	
	private UsuarioSeguridadDto getUsuario(Usuario usuario, 
			List<GrantedAuthority> authorities) {
		UsuarioSeguridadDto dto = new UsuarioSeguridadDto(
				usuario.getNomusuario(), 
				usuario.getPassword(), 
				true, true, true, usuario.getActivo(), 
				authorities);
		dto.setEmail(usuario.getEmail());
		return dto;
	}

}
