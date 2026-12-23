package ec.edu.uce.avanzada.application;

import ec.edu.uce.avanzada.domain.model.Direccion;
import ec.edu.uce.avanzada.domain.repository.DireccionRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class DireccionService {

    @Inject
    private DireccionRepository direccionRepository;

    public void guardar(Direccion direccion) {
        this.direccionRepository.create(direccion);
    }

    public Direccion buscarPorId(Integer id) {
        return this.direccionRepository.readById(id);
    }

    public void actualizar(Direccion direccion) {
        this.direccionRepository.update(direccion);
    }

    public void eliminar(Integer id) {
        this.direccionRepository.delete(id);
    }

}
