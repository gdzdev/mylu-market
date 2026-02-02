package org.galdamezlu.market.persistencia;

import org.galdamezlu.market.domain.Purchase;
import org.galdamezlu.market.domain.repository.PurchaseRepository;
import org.galdamezlu.market.persistencia.crud.CompraCrudRepository;
import org.galdamezlu.market.persistencia.entity.Compra;
import org.galdamezlu.market.persistencia.mapper.PurchaseMapper;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class ComprasRepository implements PurchaseRepository {

    private final CompraCrudRepository crudRepository;
    private final PurchaseMapper purchaseMapper;

    public ComprasRepository(CompraCrudRepository crudRepository, PurchaseMapper purchaseMapper) {
        this.crudRepository = crudRepository;
        this.purchaseMapper = purchaseMapper;
    }

    @Override
    public List<Purchase> getAll() {
        return this.purchaseMapper.toPurchases((List<Compra>) this.crudRepository.findAll());
    }

    @Override
    public Optional<List<Purchase>> getByClient(String clientId) {
        return this.crudRepository.findByClienteId(clientId)
                .map(this.purchaseMapper::toPurchases);
    }

    @Override
    public Purchase save(Purchase purchase) {
        // Convertir DTO a entidad
        Compra compra = this.purchaseMapper.toCompra(purchase);

        // Asegurarse de setear la relación bidireccional
        if (compra.getProductos() != null) {
            compra.getProductos().forEach(producto -> producto.setCompra(compra));
        }

        // Guardar en DB
        Compra saved = this.crudRepository.save(compra);

        // Devolver DTO
        return this.purchaseMapper.toPurchase(saved);
    }

}
