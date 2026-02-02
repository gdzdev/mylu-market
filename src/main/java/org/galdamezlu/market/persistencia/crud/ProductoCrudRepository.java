package org.galdamezlu.market.persistencia.crud;

import org.galdamezlu.market.persistencia.entity.Producto;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;

import java.util.List;
import java.util.Optional;

public interface ProductoCrudRepository extends CrudRepository<Producto, Integer> {

    List<Producto> findByCategoriaIdOrderByNombreAsc(int categoriaId);

    Optional<List<Producto>> findByCantidadStockLessThanAndEstado(int cantidadStock, boolean estado);

    @Query(value = "SELECT * FROM Producto WHERE id_categoria = ?", nativeQuery = true)
    List<Producto> getProductosByCategoria(int categoriaId);
}
