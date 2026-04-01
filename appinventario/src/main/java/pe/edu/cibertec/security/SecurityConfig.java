package pe.edu.cibertec.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

import pe.edu.cibertec.service.UsuarioDetalleService;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

	private final UsuarioDetalleService usuarioDetalleService;

	public SecurityConfig(UsuarioDetalleService usuarioDetalleService) {
		this.usuarioDetalleService = usuarioDetalleService;
	}
	
	@Bean
    public SecurityFilterChain configurer(HttpSecurity http) throws Exception {
        http.authorizeHttpRequests(auth ->
                auth.requestMatchers(
                        "/auth/login",
                        "/auth/login-success",
                        "/resources/**",
                        "/static/**",
                        "/css/**",
                        "/js/**",
                        "/images/**"
                ).permitAll()
                .anyRequest().authenticated()
            )
            .formLogin(login -> 
                login.loginPage("/auth/login")
                .loginProcessingUrl("/login")  
                .usernameParameter("nomusuario")
                .passwordParameter("password")
                .defaultSuccessUrl("/auth/login-success", true)
                .failureUrl("/auth/login?error")
            )
            .logout(logout -> 
            logout
            .logoutUrl("/auth/logout") // Spring entiende esto como un POST por defecto
            .logoutSuccessUrl("/auth/login?logout")
            .invalidateHttpSession(true)
            .deleteCookies("JSESSIONID")
            .permitAll()
        )
            .authenticationProvider(getAuthenticationProvider());
            
        return http.build();
    }
	
	@Bean
	public AuthenticationProvider getAuthenticationProvider() {
		DaoAuthenticationProvider provider = 
				new DaoAuthenticationProvider(usuarioDetalleService);
		provider.setPasswordEncoder(new BCryptPasswordEncoder());
		return provider;
	}
	
	@Bean
	public BCryptPasswordEncoder passwordEncoder() {
		return new BCryptPasswordEncoder();
	}
	
	
}
