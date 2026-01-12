package com.example.SimpleProductInventoryAPI.services.impl;

import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

// Local Imports
import com.example.SimpleProductInventoryAPI.mappers.Mapper;
import com.example.SimpleProductInventoryAPI.dto.ProductDto;
import com.example.SimpleProductInventoryAPI.entities.ProductEntity;
import com.example.SimpleProductInventoryAPI.services.ProductService;
import com.example.SimpleProductInventoryAPI.repositories.ProductRepository;

@Component
public class ProductServiceImpl implements ProductService {

    private final ProductRepository productRepository;
    private final Mapper<ProductEntity, ProductDto> mapper;

    public ProductServiceImpl(ProductRepository productRepository, Mapper<ProductEntity, ProductDto> mapper) {
        this.productRepository = productRepository;
        this.mapper = mapper;
    }

    @Override
    public ProductDto createProduct(ProductDto productDto) {
        ProductEntity productEntity = mapper.mapFrom(productDto);
        ProductEntity createdProductEntity = productRepository.save(productEntity);

        return mapper.mapTo(createdProductEntity);
    }

    @Override
    public List<ProductDto> getAllProducts() {
        List<ProductEntity> productEntities = productRepository.findAll();

        return productEntities
                .stream()
                .map(mapper::mapTo)
                .toList();
    }

    @Override
    public Optional<ProductDto> getProductById(Long id) {
        Optional<ProductEntity> productEntity = productRepository.findById(id);

        return productEntity.map(mapper::mapTo);
    }

    @Override
    public Optional<ProductDto> updateProduct(Long id, ProductDto productDto) {
        Optional<ProductEntity> productEntity = productRepository.findById(id);

        return productEntity
                .map(product -> {
                    productDto.setId(id);
                    mapper.mapToExistingEntity(productDto, product);

                    ProductEntity updatedProductEntity = productRepository.save(product);

                    return mapper.mapTo(updatedProductEntity);
                });
    }

    @Override
    public void deleteProductById(Long id) {
        productRepository.deleteById(id);
    }
}
