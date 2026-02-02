package org.galdamezlu.market.persistencia.crud;

import org.galdamezlu.market.persistencia.entity.Compra;
import org.springframework.data.repository.CrudRepository;

import java.util.List;
import java.util.Optional;

public interface CompraCrudRepository extends CrudRepository<Compra, Integer> {

    Optional<List<Compra>> findByClienteId(String clienteId);
}
