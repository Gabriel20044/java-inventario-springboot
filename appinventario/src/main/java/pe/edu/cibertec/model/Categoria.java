package pe.edu.cibertec.model;

import jakarta.persistence.*;

@Entity
@Table(name = "categoria")
public class Categoria {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer idcategoria;

    // 🔑 Mapeo explícito al nombre real de la columna en la BD
    @Column(name = "nomcategoria", nullable = false, length = 100)
    private String nombre;

    // Constructor vacío (requerido por JPA)
    public Categoria() {}

    // Getters y setters
    public Integer getIdcategoria() {
        return idcategoria;
    }

    public void setIdcategoria(Integer idcategoria) {
        this.idcategoria = idcategoria;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
}