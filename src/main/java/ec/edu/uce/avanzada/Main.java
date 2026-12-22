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
        // insertar persona sin pasaporte
        // Persona p1 = new Persona();
        // p1.setNombre("Alexis");
        // p1.setCedula("1753330057");
        // this.personaService.insertar(p1);

        // insertar persona con su pasaporte
        /*
         * Persona p2 = new Persona();
         * p2.setNombre("Santiago");
         * p2.setCedula("172240756");
         * //this.personaService.insertar(p2);
         * 
         * Pasaporte pa = new Pasaporte();
         * pa.setFechaEmision(LocalDate.now());
         * pa.setNumero("PA2064252");
         * pa.setPersona(p2);
         * this.pasaporteService.insertar(pa);
         * 
         */
        Persona persona = this.personaService.buscarPorId(1);
        System.out.println(persona);
        Pasaporte pasaporte = this.pasaporteService.buscarPorId(4);
        System.out.println(pasaporte);
        return 0;
    }

}