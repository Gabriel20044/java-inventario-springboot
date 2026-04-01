package pe.edu.cibertec.controller;

import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import pe.edu.cibertec.dto.*;

@Controller
@RequestMapping("/auth")
public class AuthController {
	//localhost:8080/auth/login
	@GetMapping("/login")
	public String login() {
		return "auth/login";
	}
	
	@GetMapping("/login-success")
	public String loginSuccess(HttpServletRequest request) {
		HttpSession session = request.getSession();
		UsuarioSeguridadDto dto = (UsuarioSeguridadDto)
				SecurityContextHolder.getContext()
				.getAuthentication().getPrincipal();
		session.setAttribute("nomusuario", dto.getUsername());
		session.setAttribute("email", dto.getEmail());
		return "auth/home";
	}
	
	
	@GetMapping("/")
	public String homeRedirect() {
	    return "redirect:/auth/login-success";
	}
}
