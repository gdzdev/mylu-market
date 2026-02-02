package org.galdamezlu.market.domain.services;

import org.galdamezlu.market.domain.Purchase;
import org.galdamezlu.market.domain.repository.PurchaseRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PurchaseService {

    private final PurchaseRepository repository;

    public PurchaseService(PurchaseRepository repository) {
        this.repository = repository;
    }

    public List<Purchase> getAll() {
        return this.repository.getAll();
    }

    public Optional<List<Purchase>> getPurhaseClient(String clientId) {
        return this.repository.getByClient(clientId);
    }

    public Purchase save(Purchase purchase) {
        return this.repository.save(purchase);
    }
}
