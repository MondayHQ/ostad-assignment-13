package com.example.SimpleProductInventoryAPI.mappers.impl;

import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;

// Local Imports
import com.example.SimpleProductInventoryAPI.mappers.Mapper;
import com.example.SimpleProductInventoryAPI.dto.ProductDto;
import com.example.SimpleProductInventoryAPI.entities.ProductEntity;

@Component
public class ProductMapperImpl implements Mapper<ProductEntity, ProductDto> {

    private final ModelMapper modelMapper;

    public ProductMapperImpl(ModelMapper modelMapper) {
        this.modelMapper = modelMapper;
    }

    @Override
    public ProductDto mapTo(ProductEntity productEntity) {
        return modelMapper.map(productEntity, ProductDto.class);
    }

    @Override
    public ProductEntity mapFrom(ProductDto productDto) {
        return modelMapper.map(productDto, ProductEntity.class);
    }

    @Override
    public void mapToExistingEntity(ProductDto productDto, ProductEntity productEntity) {
        modelMapper.map(productDto, productEntity);
    }

}
