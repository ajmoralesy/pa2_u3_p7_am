package ec.edu.uce.avanzada;

import java.time.LocalDate;

import ec.edu.uce.avanzada.application.ClienteService;
import ec.edu.uce.avanzada.application.DireccionService;
import ec.edu.uce.avanzada.domain.model.Cliente;
import ec.edu.uce.avanzada.domain.model.Direccion;
import io.quarkus.runtime.Quarkus;
import io.quarkus.runtime.annotations.QuarkusMain;
import jakarta.inject.Inject;

@QuarkusMain
public class Main implements io.quarkus.runtime.QuarkusApplication {

    @Inject
    private ClienteService clienteService;

    @Inject
    private DireccionService direccionService;

    public static void main(String... args) {
        Quarkus.run(Main.class, args);
    }

    @Override
    public int run(String... args) throws Exception {
        /*
         * Cliente cliente1 = new Cliente();
         * cliente1.setNombre("Valeria Morales");
         * cliente1.setCedula("1723456789");
         * cliente1.setNumeroTelefono("0998765432");
         * this.clienteService.guardar(cliente1);
         */
        
        Cliente cliente2 = new Cliente();
        cliente2.setNombre("Mateo Salazar");
        cliente2.setCedula("1711223344");
        cliente2.setNumeroTelefono("0987654321");
        //this.clienteService.guardar(cliente2);

        Direccion dir1 = new Direccion();
        dir1.setCallePrincipal("Av. Amazonas N24-100");
        dir1.setCiudad("Quito");
        dir1.setFechaVerificacion(LocalDate.now());
        dir1.setCliente(cliente2);
        this.direccionService.guardar(dir1);
        

        return 0;
    }

}