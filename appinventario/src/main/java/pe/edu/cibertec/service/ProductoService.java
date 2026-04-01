package pe.edu.cibertec.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import pe.edu.cibertec.dto.ProductoDTO;
import pe.edu.cibertec.model.Categoria;
import pe.edu.cibertec.model.Producto;
import pe.edu.cibertec.repository.ProductoRepository;
import pe.edu.cibertec.repository.CategoriaRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ProductoService {

    @Autowired
    private ProductoRepository productoRepository;

    @Autowired
    private CategoriaRepository categoriaRepository;

    public List<ProductoDTO> listarTodos() {
        return productoRepository.findAll().stream()
                .map(this::convertirADTO)
                .collect(Collectors.toList());
    }
    
    public Page<ProductoDTO> listarPaginado(Pageable pageable) {
        return productoRepository.findAll(pageable)
                .map(this::convertirADTO);
    }

    public ProductoDTO obtenerPorId(Integer id) {
        Producto producto = productoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Producto no encontrado con ID: " + id));
        return convertirADTO(producto);
    }

    public ProductoDTO crear(ProductoDTO dto) {
        if (productoRepository.existsByCodProducto(dto.getCodProducto())) {
            throw new RuntimeException("Ya existe un producto con el código: " + dto.getCodProducto());
        }

        Producto producto = new Producto();
        producto.setCodProducto(dto.getCodProducto());
        producto.setNombre(dto.getNombre());
        producto.setDescripcion(dto.getDescripcion());

        // Asignar categoría si se proporciona
        if (dto.getIdcategoria() != null) {
            Categoria categoria = categoriaRepository.findById(dto.getIdcategoria())
                    .orElseThrow(() -> new RuntimeException("Categoría no encontrada con ID: " + dto.getIdcategoria()));
            producto.setCategoria(categoria);
        }

        producto.setStockActual(dto.getStockActual() != null ? dto.getStockActual() : 0);
        producto.setPrecioUnitario(dto.getPrecioUnitario() != null ? dto.getPrecioUnitario() : java.math.BigDecimal.ZERO);
        // Activar siempre desde UI (asumimos que no se gestiona "activo/inactivo" en el formulario)
        producto.setActivo(true);

        Producto guardado = productoRepository.save(producto);
        return convertirADTO(guardado);
    }

    public ProductoDTO actualizar(Integer id, ProductoDTO dto) {
        Producto existente = productoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Producto no encontrado"));

        if (!existente.getCodProducto().equals(dto.getCodProducto()) &&
            productoRepository.existsByCodProducto(dto.getCodProducto())) {
            throw new RuntimeException("Ya existe otro producto con el código: " + dto.getCodProducto());
        }

        existente.setCodProducto(dto.getCodProducto());
        existente.setNombre(dto.getNombre());
        existente.setDescripcion(dto.getDescripcion());

        // Actualizar categoría si se proporciona
        if (dto.getIdcategoria() != null) {
            Categoria categoria = categoriaRepository.findById(dto.getIdcategoria())
                    .orElseThrow(() -> new RuntimeException("Categoría no encontrada con ID: " + dto.getIdcategoria()));
            existente.setCategoria(categoria);
        } else {
            existente.setCategoria(null); // permitir desasociar categoría
        }

        existente.setStockActual(dto.getStockActual());
        existente.setPrecioUnitario(dto.getPrecioUnitario());
        existente.setActivo(dto.getActivo());

        Producto actualizado = productoRepository.save(existente);
        return convertirADTO(actualizado);
    }

    public void eliminar(Integer id) {
        if (!productoRepository.existsById(id)) {
            throw new RuntimeException("Producto no encontrado");
        }
        productoRepository.deleteById(id);
    }
    
    public List<Producto> listarProductosActivos() {
        return productoRepository.findAll().stream()
                .filter(p -> Boolean.TRUE.equals(p.getActivo()))
                .collect(Collectors.toList());
    }
    
    

    private ProductoDTO convertirADTO(Producto p) {
        return new ProductoDTO(
            p.getIdproducto(),
            p.getCodProducto(),
            p.getNombre(),
            p.getDescripcion(),
            p.getCategoria() != null ? p.getCategoria().getIdcategoria() : null,
            p.getCategoria() != null ? p.getCategoria().getNombre() : "Sin categoría",
            p.getStockActual(),
            p.getPrecioUnitario(),
            p.getActivo()
        );
    }
}