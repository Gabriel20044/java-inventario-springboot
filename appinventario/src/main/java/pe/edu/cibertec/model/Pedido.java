package pe.edu.cibertec.model;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "pedidos")
public class Pedido {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer idpedido;

    @Column(name = "idcliente", nullable = false)
    private String idcliente;

    @Column(name = "fechapedido", nullable = false)
    private LocalDate fechapedido;

    @Column(name = "estadopedido", nullable = false)
    private String estadopedido;

    @Column(name = "total")
    private BigDecimal total;

    @Column(name = "metodopedido")
    private String metodopedido;

    @Column(name = "tipocomprobante", nullable = false)
    private String tipocomprobante;

    // Getters y Setters
    public Integer getIdpedido() { return idpedido; }
    public void setIdpedido(Integer idpedido) { this.idpedido = idpedido; }

    public String getIdcliente() { return idcliente; }
    public void setIdcliente(String idcliente) { this.idcliente = idcliente; }

    public LocalDate getFechapedido() { return fechapedido; }
    public void setFechapedido(LocalDate fechapedido) { this.fechapedido = fechapedido; }

    public String getEstadopedido() { return estadopedido; }
    public void setEstadopedido(String estadopedido) { this.estadopedido = estadopedido; }

    public BigDecimal getTotal() { return total; }
    public void setTotal(BigDecimal total) { this.total = total; }

    public String getMetodopedido() { return metodopedido; }
    public void setMetodopedido(String metodopedido) { this.metodopedido = metodopedido; }

    public String getTipocomprobante() { return tipocomprobante; }
    public void setTipocomprobante(String tipocomprobante) { this.tipocomprobante = tipocomprobante; }
}