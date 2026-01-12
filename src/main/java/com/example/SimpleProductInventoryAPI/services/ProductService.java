package com.example.SimpleProductInventoryAPI.services;

import com.example.SimpleProductInventoryAPI.dto.ProductDto;

import java.util.List;
import java.util.Optional;

public interface ProductService {

    ProductDto createProduct(ProductDto productDto);

    List<ProductDto> getAllProducts();

    Optional<ProductDto> getProductById(Long id);

    Optional<ProductDto> updateProduct(Long id, ProductDto productDto);

    void deleteProductById(Long id);

}
