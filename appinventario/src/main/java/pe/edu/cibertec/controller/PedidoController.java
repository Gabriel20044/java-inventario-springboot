package pe.edu.cibertec.controller;

import java.math.BigDecimal;
import java.time.LocalDate;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;


import pe.edu.cibertec.model.Pedido;
import pe.edu.cibertec.service.PedidoService;

@Controller
@RequestMapping("/pedidos")
public class PedidoController {

    @Autowired
    private PedidoService pedidoService;

    @GetMapping
    public String listar(Model model) {
        model.addAttribute("pedidoList", pedidoService.listarTodos());
        return "pedidos/lista-pedidos";
    }
    
    @GetMapping("/crear")
    public String mostrarFormCrear(Model model) {
        Pedido pedido = new Pedido();
        pedido.setFechapedido(LocalDate.now());
        pedido.setTotal(BigDecimal.ZERO);
        model.addAttribute("pedido", pedido);
        return "pedidos/pedido-create";
    }

    @PostMapping
    public String crearPedido(@ModelAttribute("pedido") Pedido pedido,
                              RedirectAttributes attr) {
        try {
            if (pedido.getTotal() == null) {
                pedido.setTotal(BigDecimal.ZERO);
            }
            pedidoService.guardarPedido(pedido);
            attr.addFlashAttribute("exito", "Pedido registrado correctamente.");
        } catch (Exception e) {
            e.printStackTrace();
            attr.addFlashAttribute("error", "Error al registrar el pedido");
        }
        return "redirect:/pedidos";
    }
}