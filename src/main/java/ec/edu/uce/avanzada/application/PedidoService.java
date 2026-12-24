package ec.edu.uce.avanzada.application;

import ec.edu.uce.avanzada.domain.model.Pedido;
import ec.edu.uce.avanzada.domain.repository.PedidoRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class PedidoService {

    @Inject
    private PedidoRepository pedidoRepository;

    public Pedido buscarPorId(Integer id){
        return this.pedidoRepository.buscarPorId(id);
    }

    public void eliminar(Integer id){
        this.pedidoRepository.eliminar(id);
    }

    public void actualizar(Pedido pedido){
        this.pedidoRepository.actualizar(pedido);
    }

    public void guardar(Pedido pedido){
        this.pedidoRepository.insertar(pedido);
    }
}


