package ec.edu.uce.avanzada.infraestructure.persistence.repository;
import ec.edu.uce.avanzada.domain.model.Direccion;
import ec.edu.uce.avanzada.domain.repository.DireccionRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class DireccionRepositoryImpl implements DireccionRepository {

    @Inject
    private EntityManager entityManager;

    @Override
    public void create(Direccion direccion) {
        this.entityManager.persist(direccion);
    }

    @Override
    public Direccion readById(Integer id) {
        return this.entityManager.find(Direccion.class, id);
    }

    @Override
    public void update(Direccion direccion) {
        this.entityManager.merge(direccion);
    }

    @Override
    public void delete(Integer id) {
        Direccion direccion = readById(id);
        if (direccion != null) {
            this.entityManager.remove(direccion);
        }
    }

}
