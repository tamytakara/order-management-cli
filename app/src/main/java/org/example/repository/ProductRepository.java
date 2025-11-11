package org.example.repository;

import org.example.model.Product;

import java.util.List;
import java.util.Optional;

public interface ProductRepository {
    List<Product> listProducts();
    Optional<Product> findById(int id);
    Product save(Product product);
    boolean deleteByProduct(Product product);
    boolean existsById(int id);
}
