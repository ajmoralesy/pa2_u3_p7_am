package ec.edu.uce.avanzada;

import ec.edu.uce.avanzada.application.DireccionService;

import ec.edu.uce.avanzada.domain.model.Direccion;
import io.quarkus.runtime.Quarkus;
import io.quarkus.runtime.annotations.QuarkusMain;
import jakarta.inject.Inject;

@QuarkusMain
public class Main implements io.quarkus.runtime.QuarkusApplication {

    @Inject
    private DireccionService direccionService;

    public static void main(String... args) {
        Quarkus.run(Main.class, args);
    }

    @Override
    public int run(String... args) throws Exception {
        /* 
        Cliente cliente2 = new Cliente();
        cliente2.setNombre("Mateo Salazar");
        cliente2.setCedula("1711223344");
        cliente2.setNumeroTelefono("0987654321");

        Direccion dir1 = new Direccion();
        dir1.setCallePrincipal("Av. Amazonas N24-100");
        dir1.setCiudad("Quito");
        dir1.setFechaVerificacion(LocalDate.now());
        dir1.setCliente(cliente2);
        this.direccionService.guardar(dir1);
        */


        // Con LAZY solo se consulta la tabla direcciones
        Direccion encontrada = this.direccionService.buscarPorId(1);
        System.out.println(encontrada);
        System.out.println(encontrada.getCallePrincipal());
        System.out.println(encontrada.getCiudad());

        return 0;
    }

}