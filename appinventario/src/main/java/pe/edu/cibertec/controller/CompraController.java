package pe.edu.cibertec.controller;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.fasterxml.jackson.databind.ObjectMapper;

import pe.edu.cibertec.dto.CompraCabDTO;
import pe.edu.cibertec.model.Producto;
import pe.edu.cibertec.model.Proveedor;
import pe.edu.cibertec.service.CompraService;
import pe.edu.cibertec.service.ProductoService;
import pe.edu.cibertec.service.ProveedorService;

@Controller
@RequestMapping("/compras")
public class CompraController {

    @Autowired
    private CompraService compraService;
    
    @Autowired
    private ProveedorService proveedorService;
    
    @Autowired
    private ProductoService productoService;

    @GetMapping
    public String listar(Model model) {
        model.addAttribute("compraList", compraService.listarTodas());
        return "compras/lista-compras";
    }

    @GetMapping("/crear")
    public String mostrarFormCrear(Model model) {
        System.out.println(">>> Cargando formulario de compra");
        
        CompraCabDTO compra = new CompraCabDTO();
        compra.setEstado(1);
        compra.setUsrReg(1);
        compra.setFecReg(LocalDateTime.now());
        model.addAttribute("compra", compra);
        
        model.addAttribute("proveedorList", proveedorService.listarProveedoresActivos());
        
        // Verifica que productoList no sea null
        List<Producto> productos = productoService.listarProductosActivos();
        System.out.println(">>> Productos cargados: " + (productos != null ? productos.size() : "null"));
        model.addAttribute("productoList", productos);
        
        return "compras/compra-create";
    }

    @PostMapping
    public String crearCompra(@ModelAttribute("compra") CompraCabDTO compra,
                              @RequestParam String detalleJson,
                              RedirectAttributes attr) {
        try {
            // Parsear el detalle desde JSON
            ObjectMapper mapper = new ObjectMapper();
            CompraCabDTO.CompraDetDTO[] detalleArray = 
                mapper.readValue(detalleJson, CompraCabDTO.CompraDetDTO[].class);
            
            // Asignar el detalle al DTO de compra
            compra.setDetalle(new ArrayList<>(Arrays.asList(detalleArray)));
            
            // Guardar la compra con su detalle
            compraService.guardarCompraConDetalle(compra);
            
            attr.addFlashAttribute("exito", "Compra registrada correctamente.");
            return "redirect:/compras";
            
        } catch (Exception e) {
            e.printStackTrace();
            attr.addFlashAttribute("error", "Error al registrar la compra: " + e.getMessage());
            return "redirect:/compras/crear";
        }
    }
}