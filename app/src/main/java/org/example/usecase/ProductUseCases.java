package org.example.usecase;

import java.util.List;

import org.example.service.dto.CreateProductRequest;
import org.example.service.dto.ProductDto;

public interface ProductUseCases {
    int create(CreateProductRequest request);
    List<ProductDto> listAll();
    boolean rename(int id, String newName);
    boolean changePrice(int id, double newPrice);
    boolean adjustStock(int id, int delta);
    boolean delete(int id);
}
