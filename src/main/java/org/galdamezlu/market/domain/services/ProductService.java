package org.galdamezlu.market.domain.services;

import org.galdamezlu.market.domain.Product;
import org.galdamezlu.market.domain.repository.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProductService {

    private final ProductRepository productRepository;

    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    public List<Product> getAll() {
        return this.productRepository.getAll();
    }

    public Optional<Product> getProduct(int productId) {
        return this.productRepository.getById(productId);
    }

    public Optional<List<Product>> getByCategory(int categoryId) {
        return this.productRepository.getByCategory(categoryId);
    }

    public Product save(Product product) {
        return this.productRepository.save(product);
    }

    public boolean delete(int productId) {
        return this.getProduct(productId).map(product -> {
            this.productRepository.deleteById(productId);
            return true;
        }).orElse(false);
    }
}
