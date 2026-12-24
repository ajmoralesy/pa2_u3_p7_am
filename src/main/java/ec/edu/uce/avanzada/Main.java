package ec.edu.uce.avanzada;

import java.time.LocalDate;
import java.util.List;

import com.arjuna.ats.internal.jdbc.drivers.modifiers.list;

import ec.edu.uce.avanzada.application.ClienteService;
import ec.edu.uce.avanzada.application.PedidoService;
import ec.edu.uce.avanzada.domain.model.Cliente;
import ec.edu.uce.avanzada.domain.model.Pedido;
import io.quarkus.runtime.Quarkus;
import io.quarkus.runtime.annotations.QuarkusMain;
import jakarta.inject.Inject;

@QuarkusMain
public class Main implements io.quarkus.runtime.QuarkusApplication {

    @Inject
    private ClienteService clienteService;
    @Inject
    private PedidoService pedidoService;

    public static void main(String... args) {
        Quarkus.run(Main.class, args);
    }

    @Override
    public int run(String... args) throws Exception {
        Cliente cliente = new Cliente();
        cliente.setNombre("Juan Pérez");
        cliente.setCedula("1723456789");

        Pedido p1 = new Pedido();
        p1.setNumero("PED-001");
        p1.setFecha(LocalDate.now());
        p1.setCliente(cliente);

        Pedido p2 = new Pedido();
        p2.setNumero("PED-002");
        p2.setFecha(LocalDate.now());
        p2.setCliente(cliente);

        Pedido p3 = new Pedido();
        p3.setNumero("PED-003");
        p3.setFecha(LocalDate.now());
        p3.setCliente(cliente);

        cliente.setPedidos(List.of(p1, p2, p3));
        this.clienteService.guardar(cliente);

        Cliente guardado = this.clienteService.buscarPorId(cliente.getId());

        System.out.println("Cliente: " + guardado);
        for (Pedido pedido : guardado.getPedidos()) {
            System.out.println("  -> " + pedido);
        }

        return 0;
    }

}