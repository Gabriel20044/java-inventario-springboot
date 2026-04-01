package pe.edu.cibertec.dto;

import java.math.BigDecimal;
import jakarta.validation.constraints.*;

public class ProductoDTO {

    private Integer idproducto;

    @NotBlank(message = "El código del producto es obligatorio")
    @Size(max = 50, message = "El código no debe exceder los 50 caracteres")
    private String codProducto;

    @NotBlank(message = "El nombre del producto es obligatorio")
    @Size(max = 100, message = "El nombre no debe exceder los 100 caracteres")
    private String nombre;

    @Size(max = 255, message = "La descripción es demasiado larga")
    private String descripcion;

    private Integer idcategoria;       // ← ID de la categoría (clave foránea)
    private String nombreCategoria;    // ← Solo para mostrar en la tabla (lectura)

    @NotNull(message = "El stock es obligatorio")
    @Min(value = 0, message = "El stock no puede ser negativo")
    private Integer stockActual;

    @NotNull(message = "El precio es obligatorio")
    @DecimalMin(value = "0.01", message = "El precio debe ser mayor a cero")
    private BigDecimal precioUnitario;

    private Boolean activo;

    // Constructor vacío (obligatorio para Thymeleaf + Spring MVC)
    public ProductoDTO() {}

    // Constructor completo (usado al convertir desde la entidad Producto)
    public ProductoDTO(
        Integer idproducto,
        String codProducto,
        String nombre,
        String descripcion,
        Integer idcategoria,
        String nombreCategoria,
        Integer stockActual,
        BigDecimal precioUnitario,
        Boolean activo
    ) {
        this.idproducto = idproducto;
        this.codProducto = codProducto;
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.idcategoria = idcategoria;
        this.nombreCategoria = nombreCategoria;
        this.stockActual = stockActual;
        this.precioUnitario = precioUnitario;
        this.activo = activo;
    }

    // Getters y Setters
    public Integer getIdproducto() {
        return idproducto;
    }

    public void setIdproducto(Integer idproducto) {
        this.idproducto = idproducto;
    }

    public String getCodProducto() {
        return codProducto;
    }

    public void setCodProducto(String codProducto) {
        this.codProducto = codProducto;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public Integer getIdcategoria() {
        return idcategoria;
    }

    public void setIdcategoria(Integer idcategoria) {
        this.idcategoria = idcategoria;
    }

    public String getNombreCategoria() {
        return nombreCategoria;
    }

    public void setNombreCategoria(String nombreCategoria) {
        this.nombreCategoria = nombreCategoria;
    }

    public Integer getStockActual() {
        return stockActual;
    }

    public void setStockActual(Integer stockActual) {
        this.stockActual = stockActual;
    }

    public BigDecimal getPrecioUnitario() {
        return precioUnitario;
    }

    public void setPrecioUnitario(BigDecimal precioUnitario) {
        this.precioUnitario = precioUnitario;
    }

    public Boolean getActivo() {
        return activo;
    }

    public void setActivo(Boolean activo) {
        this.activo = activo;
    }

    // Método útil para mostrar "Activo"/"Inactivo" en la vista
    public String getEstadoTexto() {
        return Boolean.TRUE.equals(activo) ? "Activo" : "Inactivo";
    }
}