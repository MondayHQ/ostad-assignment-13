package com.example.SimpleProductInventoryAPI.controllers;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.validation.annotation.Validated;

import java.util.List;
import java.util.Optional;

// Local Imports
import com.example.SimpleProductInventoryAPI.dto.ProductDto;
import com.example.SimpleProductInventoryAPI.dto.OnProductCreate;
import com.example.SimpleProductInventoryAPI.dto.OnProductUpdate;
import com.example.SimpleProductInventoryAPI.services.ProductService;

@RestController
public class ProductController {

    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    @PostMapping
    public ResponseEntity<ProductDto> createProduct(@Validated(OnProductCreate.class) @RequestBody ProductDto productDto) {
        ProductDto createdProductDto = productService.createProduct(productDto);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdProductDto);
    }

    @GetMapping
    public ResponseEntity<List<ProductDto>> getAllProducts() {
        List<ProductDto> productDtoList = productService.getAllProducts();
        return ResponseEntity.ok(productDtoList);
    }

    @GetMapping(path = "{id}")
    public ResponseEntity<ProductDto> getProductById(@PathVariable Long id) {
        Optional<ProductDto> productDto = productService.getProductById(id);

        return productDto.map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    @PutMapping(path = "{id}")
    public ResponseEntity<ProductDto> updateProduct(
            @PathVariable Long id,
            @Validated(OnProductUpdate.class) @RequestBody ProductDto productDto
    ) {
        Optional<ProductDto> updatedProductDto = productService.updateProduct(id, productDto);

        return updatedProductDto.map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping(path = "{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteProduct(@PathVariable Long id) {
        productService.deleteProductById(id);
    }

}
