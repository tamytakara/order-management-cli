package org.example.service;

import org.example.service.dto.CreateProductRequest;
import org.example.service.dto.ProductDto;
import org.example.model.Product;
import org.example.repository.InMemoryProductRepository;
import org.example.usecase.ProductUseCases;

import java.util.List;
import java.util.Optional;

public class ProductService implements ProductUseCases {
    private final InMemoryProductRepository repository;

    public ProductService(){
        this.repository = new InMemoryProductRepository();
    }


    @Override
    public int create(CreateProductRequest request) {
        Product new_product = new Product(request.name(), request.price(), request.stock());
        new_product = repository.save(new_product);

        return new_product.getId();
    }

    @Override
    public List<ProductDto> listAll() {
        return repository.listProducts().stream()
                .map(p -> new ProductDto(p.getId(), p.getName(), p.getPrice(), p.getStock()))
                .toList();
    }

    @Override
    public boolean rename(int id, String newName) {
        Optional<Product> product = repository.findById(id);
        product.ifPresent(p -> {
            p.setName(newName);
            repository.save(p);
        });
        return product.isPresent();

    }

    @Override
    public boolean changePrice(int id, double newPrice) {
        Optional<Product> product = repository.findById(id);
        product.ifPresent(p -> {
            p.setPrice(newPrice);
            repository.save(p);
        });
        return product.isPresent();
    }

    @Override
    public boolean adjustStock(int id, int delta) {
        Optional<Product> product = repository.findById(id);
        product.ifPresent(p -> {
            p.setStock(p.getStock() + delta);
            repository.save(p);
        });
        return product.isPresent();
    }

    @Override
    public boolean delete(int id) {
        Optional<Product> product = repository.findById(id);
        product.ifPresent(repository::deleteByProduct);
        return product.isPresent();
    }

    public boolean existsId(int id){
        return repository.existsById(id);
    }
}
