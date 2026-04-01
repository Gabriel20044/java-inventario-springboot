package pe.edu.cibertec.model;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "compras_cab")
public class CompraCab {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer idCompra;

    @Column(name = "serie", nullable = false, length = 5)
    private String serie;

    @Column(name = "numero", nullable = false, length = 15)
    private String numero;

    @Column(name = "fecha_compra", nullable = false)
    private LocalDate fechaCompra;

    @Column(name = "id_proveedor", nullable = false)
    private Integer idProveedor;

    @Column(name = "estado", nullable = false)
    private Integer estado; // 1 = Activo, 0 = Anulado

    @Column(name = "usr_reg", nullable = false)
    private Integer usrReg;

    @Column(name = "fec_reg", nullable = false)
    private LocalDateTime fecReg;

    // Getters y Setters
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

    public Integer getEstado() { return estado; }
    public void setEstado(Integer estado) { this.estado = estado; }

    public Integer getUsrReg() { return usrReg; }
    public void setUsrReg(Integer usrReg) { this.usrReg = usrReg; }

    public LocalDateTime getFecReg() { return fecReg; }
    public void setFecReg(LocalDateTime fecReg) { this.fecReg = fecReg; }
}