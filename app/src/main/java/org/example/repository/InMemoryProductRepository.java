package org.example.repository;

import org.example.model.Product;

import java.util.*;
import java.util.concurrent.atomic.AtomicInteger;

public class InMemoryProductRepository implements ProductRepository{
    private final Map<Integer, Product> db = new HashMap<>();
    private final AtomicInteger idSeq = new AtomicInteger(0);

    @Override
    public Optional<Product> findById(int id) {
        return Optional.ofNullable(db.get(id));
    }

    @Override
    public List<Product> listProducts() {
        return new ArrayList<>(db.values());
    }

    @Override
    public Product save(Product product) {
        if (product.getId() <= 0) {
            int newId = idSeq.incrementAndGet();
            product.setId(newId);
        }
        db.put(product.getId(), product);
        return product;
    }

    @Override
    public boolean deleteByProduct(Product product) {
        return db.remove(product.getId()) != null;
    }

    @Override
    public boolean existsById(int id) {
        return db.containsKey(id);
    }
}
