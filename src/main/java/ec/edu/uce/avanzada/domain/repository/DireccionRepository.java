package ec.edu.uce.avanzada.domain.repository;

import ec.edu.uce.avanzada.domain.model.Direccion;

public interface DireccionRepository {

    public void create(Direccion direccion);

    public Direccion readById(Integer id);

    public void update(Direccion direccion);

    public void delete(Integer id);

}
