package pe.edu.cibertec.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import pe.edu.cibertec.dto.PedidoDTO;
import pe.edu.cibertec.model.Pedido;
import pe.edu.cibertec.repository.PedidoRepository;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class PedidoService {

    @Autowired
    private PedidoRepository pedidoRepository;

    public List<PedidoDTO> listarTodos() {
        return pedidoRepository.findAll().stream()
                .map(this::convertirADTO)
                .collect(Collectors.toList());
    }

    // Método que faltaba
    public void guardarPedido(Pedido pedido) {
        pedidoRepository.save(pedido);
    }

    private PedidoDTO convertirADTO(Pedido p) {
        return new PedidoDTO(
            p.getIdpedido(),
            p.getIdcliente(),
            p.getFechapedido(),
            p.getEstadopedido(),
            p.getTotal(),
            p.getMetodopedido(),
            p.getTipocomprobante()
        );
    }
}