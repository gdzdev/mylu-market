package org.galdamezlu.market.persistencia;

import org.galdamezlu.market.domain.Product;
import org.galdamezlu.market.domain.repository.ProductRepository;
import org.galdamezlu.market.persistencia.crud.ProductoCrudRepository;
import org.galdamezlu.market.persistencia.entity.Producto;
import org.galdamezlu.market.persistencia.mapper.ProductMapper;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class ProductoRepository implements ProductRepository {

    private final ProductoCrudRepository productoCrudRepository;
    private final ProductMapper mapper;

    public ProductoRepository(ProductoCrudRepository productoCrudRepository, ProductMapper mapper) {
        this.productoCrudRepository = productoCrudRepository;
        this.mapper = mapper;
    }

    @Override
    public List<Product> getAll() {
        List<Producto> productos = (List<Producto>) this.productoCrudRepository.findAll();
        return mapper.toProducts(productos);
    }

    @Override
    public Optional<List<Product>> getByCategory(int categoryId) {
        List<Producto> productos = productoCrudRepository.findByCategoriaIdOrderByNombreAsc(categoryId);
        return Optional.of(mapper.toProducts(productos));
    }

    @Override
    public Optional<List<Product>> getScarseProducts(int quantity) {
        Optional<List<Producto>> productos = this.productoCrudRepository.findByCantidadStockLessThanAndEstado(quantity, true);
        return productos.map(prod -> mapper.toProducts(prod));
    }

    @Override
    public Optional<Product> getById(int productId) {
        return this.productoCrudRepository.findById(productId).map(prod -> mapper.toProduct(prod));
    }

    @Override
    public Product save(Product product) {
        return mapper.toProduct(this.productoCrudRepository.save(mapper.toProducto(product)));
    }

    @Override
    public void deleteById(int productId) {
        this.productoCrudRepository.deleteById(productId);
    }
}
