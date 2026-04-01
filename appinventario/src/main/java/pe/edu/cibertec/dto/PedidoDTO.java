package pe.edu.cibertec.dto;

import java.math.BigDecimal;
import java.time.LocalDate;

public class PedidoDTO {

    private Integer idpedido;
    private String idcliente;
    private LocalDate fechapedido;
    private String estadopedido;
    private BigDecimal total;
    private String metodopedido;
    private String tipocomprobante;

    public PedidoDTO() {}

    public PedidoDTO(Integer idpedido, String idcliente, LocalDate fechapedido, String estadopedido,
                     BigDecimal total, String metodopedido, String tipocomprobante) {
        this.idpedido = idpedido;
        this.idcliente = idcliente;
        this.fechapedido = fechapedido;
        this.estadopedido = estadopedido;
        this.total = total;
        this.metodopedido = metodopedido;
        this.tipocomprobante = tipocomprobante;
    }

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