package pe.edu.cibertec.controller;

import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Page;

import pe.edu.cibertec.dto.ProductoDTO;
import pe.edu.cibertec.repository.CategoriaRepository;
import pe.edu.cibertec.service.ProductoService;

@Controller
@RequestMapping("/inventario")
public class ProductoController {

	
	//Autowired son las INYECCIONES
    @Autowired
    private ProductoService productoService;
    
    @Autowired
    private CategoriaRepository CategoriaRepository;

    // LISTAR (ya lo tenías bien)
    @GetMapping
    public String listar(
            @RequestParam(defaultValue = "0") Integer page,
            @RequestParam(defaultValue = "10") Integer size,
            Model model) {

        // Validar size
        if (size <= 0) size = 10;
        if (size > 100) size = 100;

        Pageable pageable = PageRequest.of(page, size);
        Page<ProductoDTO> pagina = productoService.listarPaginado(pageable);

        model.addAttribute("productoList", pagina.getContent());
        model.addAttribute("paginaActual", pagina.getNumber());
        model.addAttribute("paginaActualUsuario", page);     
        model.addAttribute("totalPaginas", pagina.getTotalPages());
        model.addAttribute("tamanioPagina", size); // para el selector
        return "inventario/inventario";
    }

    // FORMULARIO CREAR
    @GetMapping("/crear")
    public String mostrarFormCrear(Model model) {
        model.addAttribute("producto", new ProductoDTO());
        model.addAttribute("categorias", CategoriaRepository.findAll()); 
        return "inventario/formulario"; // ← nueva vista
    }
    
    
    // FORMULARIO EDITAR
    @GetMapping("/editar/{id}")
    public String mostrarFormEditar(@PathVariable Integer id, Model model) {
        ProductoDTO producto = productoService.obtenerPorId(id);
        if (producto == null) {
            return "redirect:/inventario";
        }
        model.addAttribute("producto", producto);
        model.addAttribute("categorias", CategoriaRepository.findAll());
        return "inventario/formulario";
    }

    // GUARDAR NUEVO (procesa el POST del formulario)
    @PostMapping
    public String crear(@Valid @ModelAttribute("producto") ProductoDTO dto,
                        BindingResult result,
                        RedirectAttributes attr) {
        if (result.hasErrors()) {
            attr.addFlashAttribute("error", "Por favor corrige los errores del formulario.");
            return "redirect:/inventario/crear";
        }
        productoService.crear(dto);
        attr.addFlashAttribute("exito", "Producto registrado correctamente.");
        return "redirect:/inventario";
    }

    // ACTUALIZAR (procesa el POST de edición)
    @PostMapping("/editar")
    public String actualizar(@Valid @ModelAttribute("producto") ProductoDTO dto,
                             BindingResult result,
                             RedirectAttributes attr) {
        if (result.hasErrors()) {
            attr.addFlashAttribute("error", "Por favor corrige los errores del formulario.");
            return "redirect:/inventario/editar/" + dto.getIdproducto();
        }
        productoService.actualizar(dto.getIdproducto(), dto);
        attr.addFlashAttribute("exito", "Producto actualizado correctamente.");
        return "redirect:/inventario";
    }

    // ELIMINAR (vía POST desde formulario)
    @PostMapping("/eliminar/{id}")
    public String eliminar(@PathVariable Integer id, RedirectAttributes attr) {
        productoService.eliminar(id);
        attr.addFlashAttribute("exito", "Producto eliminado.");
        return "redirect:/inventario";
    }
}