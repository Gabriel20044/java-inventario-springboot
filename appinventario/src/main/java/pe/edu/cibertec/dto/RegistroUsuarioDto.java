package pe.edu.cibertec.dto;

import java.util.Set;
import jakarta.validation.constraints.*;

public class RegistroUsuarioDto {

    private Integer idusuario;

    @NotBlank(message = "El nombre de usuario es obligatorio")
    @Size(min = 3, max = 30, message = "El usuario debe tener entre 3 y 30 caracteres")
    @Pattern(regexp = "^[a-zA-Z0-9_]+$", message = "El usuario solo puede contener letras, números y guion bajo")
    private String nomusuario;

    @NotBlank(message = "Los nombres son obligatorios")
    @Size(max = 50, message = "Los nombres son demasiado largos")
    private String nombres;

    @NotBlank(message = "Los apellidos son obligatorios")
    @Size(max = 50, message = "Los apellidos son demasiado largos")
    private String apellidos;

    @NotBlank(message = "El email es obligatorio")
    @Email(message = "El formato del email no es válido")
    private String email;

    @NotBlank(message = "La contraseña es obligatoria")
    @Size(min = 6, message = "La contraseña debe tener al menos 6 caracteres")
    private String password;

    // No se valida "activo" porque se establece por defecto en el service
    private Boolean activo = true;

    @NotNull(message = "Selecciona al menos un rol")
    @NotEmpty(message = "Selecciona al menos un rol")
    private Set<Integer> rolesSeleccionados;

    // === Constructores ===
    public RegistroUsuarioDto() {}

    // === Getters y Setters ===
    public Integer getIdusuario() {
        return idusuario;
    }
    public void setIdusuario(Integer idusuario) {
        this.idusuario = idusuario;
    }

    public String getNomusuario() {
        return nomusuario;
    }
    public void setNomusuario(String nomusuario) {
        this.nomusuario = nomusuario;
    }

    public String getNombres() {
        return nombres;
    }
    public void setNombres(String nombres) {
        this.nombres = nombres;
    }

    public String getApellidos() {
        return apellidos;
    }
    public void setApellidos(String apellidos) {
        this.apellidos = apellidos;
    }

    public String getEmail() {
        return email;
    }
    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }
    public void setPassword(String password) {
        this.password = password;
    }

    public Boolean getActivo() {
        return activo;
    }
    public void setActivo(Boolean activo) {
        this.activo = activo;
    }

    public Set<Integer> getRolesSeleccionados() {
        return rolesSeleccionados;
    }
    public void setRolesSeleccionados(Set<Integer> rolesSeleccionados) {
        this.rolesSeleccionados = rolesSeleccionados;
    }
}