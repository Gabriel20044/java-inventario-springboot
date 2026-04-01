package pe.edu.cibertec.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.PathVariable;
import jakarta.validation.Valid;

import pe.edu.cibertec.dto.RegistroUsuarioDto;
import pe.edu.cibertec.model.Rol;
import pe.edu.cibertec.model.Usuario;
import pe.edu.cibertec.service.RolService;
import pe.edu.cibertec.service.UsuarioService;

@Controller
@RequestMapping("/seguridad")
public class SeguridadController {

    @Autowired
    private UsuarioService usuarioService;
    
    @Autowired
    private RolService rolService;
	
    @GetMapping("/index")
    public String index(Model model) {
        List<Usuario> usuarios = usuarioService.obtenerUsuarios();
        model.addAttribute("usuarioList", usuarios);
        return "security/index";
    }
	
	@GetMapping("/user/crear")
	public String registrarUsuario(Model model) {
		List<Rol> roles = rolService.obtenerRoles();
		model.addAttribute("usuario", new RegistroUsuarioDto());
		model.addAttribute("rolList", roles);
		return "security/user-create";
	}
	
	@PostMapping("/user/crear")
	public String registrarUsuario(
			@Valid @ModelAttribute("usuario") RegistroUsuarioDto usuario, // ← @Valid
			BindingResult result, // ← para capturar errores
			Model model) { // ← para devolver datos al formulario
		
		// Si hay errores de validación, volvemos al formulario
		if (result.hasErrors()) {
			model.addAttribute("rolList", rolService.obtenerRoles());
			return "security/user-create";
		}
		
		// Si no hay errores, registramos el usuario
		usuarioService.registrarUsuario(usuario);
		
		// Redirigimos a la lista con mensaje de éxito
		return "redirect:/seguridad/index?exito=Usuario registrado correctamente";
	}
	
	@GetMapping("/user/editar/{id}")
	public String editarForm(@PathVariable Integer id, Model model) {
	    RegistroUsuarioDto usuario = usuarioService.obtenerParaEdicion(id);
	    List<Rol> roles = rolService.obtenerRoles();
	    model.addAttribute("usuario", usuario);
	    model.addAttribute("rolList", roles);
	    return "security/user-edit";
	}

	@PostMapping("/user/editar")
	public String editar(
	        @Valid @ModelAttribute("usuario") RegistroUsuarioDto usuario,
	        BindingResult result,
	        Model model) {
	    if (result.hasErrors()) {
	        model.addAttribute("rolList", rolService.obtenerRoles());
	        return "security/user-edit";
	    }
	    usuarioService.actualizarUsuario(usuario);
	    return "redirect:/seguridad/index?exito=Usuario actualizado correctamente";
	}
	
}