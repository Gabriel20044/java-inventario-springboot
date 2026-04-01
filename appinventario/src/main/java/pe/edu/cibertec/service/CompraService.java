package pe.edu.cibertec.service;

import java.math.BigDecimal;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import pe.edu.cibertec.dto.CompraCabDTO;
import pe.edu.cibertec.model.CompraCab;
import pe.edu.cibertec.model.CompraDet;
import pe.edu.cibertec.model.Producto;
import pe.edu.cibertec.model.Proveedor;
import pe.edu.cibertec.repository.CompraCabRepository;
import pe.edu.cibertec.repository.CompraDetRepository;
import pe.edu.cibertec.repository.ProductoRepository;
import pe.edu.cibertec.repository.ProveedorRepository;

@Service
public class CompraService {

    @Autowired
    private CompraCabRepository compraCabRepository;

    @Autowired
    private CompraDetRepository compraDetRepository;

    @Autowired
    private ProveedorRepository proveedorRepository;

    @Autowired
    private ProductoRepository productoRepository;

    public List<CompraCabDTO> listarTodas() {
        return compraCabRepository.findAll().stream()
                .map(this::convertirADTO)
                .collect(Collectors.toList());
    }

    @Transactional
    public void guardarCompraConDetalle(CompraCabDTO dto) {

        CompraCab cabecera = new CompraCab();
        cabecera.setIdCompra(dto.getIdCompra());
        cabecera.setSerie(dto.getSerie());
        cabecera.setNumero(dto.getNumero());
        cabecera.setFechaCompra(dto.getFechaCompra());
        cabecera.setIdProveedor(dto.getIdProveedor());
        cabecera.setEstado(dto.getEstado());
        cabecera.setUsrReg(dto.getUsrReg());
        cabecera.setFecReg(dto.getFecReg());

        CompraCab cabeceraGuardada = compraCabRepository.save(cabecera);

        if (dto.getDetalle() != null && !dto.getDetalle().isEmpty()) {
            for (CompraCabDTO.CompraDetDTO item : dto.getDetalle()) {
                CompraDet detalle = new CompraDet();
                detalle.setIdCompra(cabeceraGuardada.getIdCompra());
                detalle.setIdProducto(item.getIdProducto());
                detalle.setCantidad(item.getCantidad());
                detalle.setPrecio(item.getPrecio());
                compraDetRepository.save(detalle);

                Producto producto = productoRepository.findById(item.getIdProducto())
                        .orElseThrow(() -> new RuntimeException("Producto no encontrado: " + item.getIdProducto()));

                if (item.getCantidad() == null || item.getCantidad().compareTo(BigDecimal.ZERO) <= 0) {
                    throw new RuntimeException("Cantidad inválida para el producto: " + producto.getNombre());
                }


                int cantidadEntera = item.getCantidad().intValue();
                int nuevoStock = producto.getStockActual() + cantidadEntera; 


                if (nuevoStock < 0) {
                    throw new RuntimeException("Stock insuficiente para el producto: " + producto.getNombre());
                }

                producto.setStockActual(nuevoStock);
                productoRepository.save(producto);
            }
        }
    }

    private CompraCabDTO convertirADTO(CompraCab c) {
        CompraCabDTO dto = new CompraCabDTO();
        dto.setIdCompra(c.getIdCompra());
        dto.setSerie(c.getSerie());
        dto.setNumero(c.getNumero());
        dto.setFechaCompra(c.getFechaCompra());
        dto.setIdProveedor(c.getIdProveedor());
        dto.setEstado(c.getEstado());
        dto.setUsrReg(c.getUsrReg());
        dto.setFecReg(c.getFecReg());

        if (c.getIdProveedor() != null) {
            Proveedor p = proveedorRepository.findById(c.getIdProveedor()).orElse(null);
            if (p != null) {
                dto.setNombreProveedor(p.getRazonSocial());
            }
        }
        return dto;
    }
}