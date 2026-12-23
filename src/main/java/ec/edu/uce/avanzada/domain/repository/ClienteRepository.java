package ec.edu.uce.avanzada.domain.repository;

import ec.edu.uce.avanzada.domain.model.Cliente;

public interface ClienteRepository {

    public void create(Cliente cliente);

    public Cliente readById(Integer id);

    public void update(Cliente cliente);

    public void delete(Integer id);
}
