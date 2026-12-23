package ec.edu.uce.avanzada;

import ec.edu.uce.avanzada.application.PasaporteService;
import ec.edu.uce.avanzada.application.PersonaService;
import ec.edu.uce.avanzada.domain.model.Pasaporte;
import ec.edu.uce.avanzada.domain.model.Persona;
import io.quarkus.runtime.Quarkus;
import io.quarkus.runtime.annotations.QuarkusMain;
import jakarta.inject.Inject;

@QuarkusMain
public class Main implements io.quarkus.runtime.QuarkusApplication {

    @Inject
    private PersonaService personaService;

    @Inject
    private PasaporteService pasaporteService;;

    public static void main(String... args) {
        Quarkus.run(Main.class, args);
    }

    @Override
    public int run(String... args) throws Exception {
        Pasaporte pasaporte = this.pasaporteService.buscarPorId(4);
        System.out.println(pasaporte.getNumero());
        System.out.println(pasaporte.getFechaEmision());
        return 0;
    }

}