package pe.edu.cibertec.dto;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.List;

public class CompraCabDTO {

    private Integer idCompra;
    private String serie;
    private String numero;
    private LocalDate fechaCompra;
    private Integer idProveedor;
    private String nombreProveedor; 
    private Integer estado;
    private Integer usrReg;
    private LocalDateTime fecReg;


    public CompraCabDTO() {}


    public Integer getIdCompra() { return idCompra; }
    public void setIdCompra(Integer idCompra) { this.idCompra = idCompra; }

    public String getSerie() { return serie; }
    public void setSerie(String serie) { this.serie = serie; }

    public String getNumero() { return numero; }
    public void setNumero(String numero) { this.numero = numero; }

    public LocalDate getFechaCompra() { return fechaCompra; }
    public void setFechaCompra(LocalDate fechaCompra) { this.fechaCompra = fechaCompra; }

    public Integer getIdProveedor() { return idProveedor; }
    public void setIdProveedor(Integer idProveedor) { this.idProveedor = idProveedor; }

    public String getNombreProveedor() { return nombreProveedor; }
    public void setNombreProveedor(String nombreProveedor) { this.nombreProveedor = nombreProveedor; }

    public Integer getEstado() { return estado; }
    public void setEstado(Integer estado) { this.estado = estado; }

    public Integer getUsrReg() { return usrReg; }
    public void setUsrReg(Integer usrReg) { this.usrReg = usrReg; }

    public LocalDateTime getFecReg() { return fecReg; }
    public void setFecReg(LocalDateTime fecReg) { this.fecReg = fecReg; }


    public String getEstadoTexto() {
        return estado == 1 ? "Activo" : "Anulado";
    }   

    private List<CompraDetDTO> detalle = new ArrayList<>();


    public List<CompraDetDTO> getDetalle() { return detalle; }
    public void setDetalle(List<CompraDetDTO> detalle) { this.detalle = detalle; }


    public static class CompraDetDTO {
        private Integer idCompraDet;
        private Integer idProducto;
        private String nombreProducto;
        private BigDecimal cantidad;
        private BigDecimal precio;

        // Getters y Setters
        public Integer getIdCompraDet() { return idCompraDet; }
        public void setIdCompraDet(Integer idCompraDet) { this.idCompraDet = idCompraDet; }

        public Integer getIdProducto() { return idProducto; }
        public void setIdProducto(Integer idProducto) { this.idProducto = idProducto; }

        public String getNombreProducto() { return nombreProducto; }
        public void setNombreProducto(String nombreProducto) { this.nombreProducto = nombreProducto; }

        public BigDecimal getCantidad() { return cantidad; }
        public void setCantidad(BigDecimal cantidad) { this.cantidad = cantidad; }

        public BigDecimal getPrecio() { return precio; }
        public void setPrecio(BigDecimal precio) { this.precio = precio; }


        public BigDecimal getSubtotal() {
            if (cantidad != null && precio != null) {
                return cantidad.multiply(precio).setScale(2, RoundingMode.HALF_UP);
            }
            return BigDecimal.ZERO;
        }
    }
}
