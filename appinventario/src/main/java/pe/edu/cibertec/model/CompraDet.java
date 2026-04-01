package pe.edu.cibertec.model;

import jakarta.persistence.*;
import java.math.BigDecimal;

@Entity
@Table(name = "compras_det")
public class CompraDet {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer idCompraDet;

    @Column(name = "id_compra")
    private Integer idCompra;

    @Column(name = "id_producto")
    private Integer idProducto;

    @Column(name = "cantidad", precision = 20, scale = 6)
    private BigDecimal cantidad;

    @Column(name = "precio", precision = 20, scale = 6)
    private BigDecimal precio;

    // Getters y Setters
    public Integer getIdCompraDet() { return idCompraDet; }
    public void setIdCompraDet(Integer idCompraDet) { this.idCompraDet = idCompraDet; }

    public Integer getIdCompra() { return idCompra; }
    public void setIdCompra(Integer idCompra) { this.idCompra = idCompra; }

    public Integer getIdProducto() { return idProducto; }
    public void setIdProducto(Integer idProducto) { this.idProducto = idProducto; }

    public BigDecimal getCantidad() { return cantidad; }
    public void setCantidad(BigDecimal cantidad) { this.cantidad = cantidad; }

    public BigDecimal getPrecio() { return precio; }
    public void setPrecio(BigDecimal precio) { this.precio = precio; }
}
