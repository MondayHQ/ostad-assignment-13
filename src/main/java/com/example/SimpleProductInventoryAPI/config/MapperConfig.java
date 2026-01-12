package com.example.SimpleProductInventoryAPI.config;

import org.modelmapper.ModelMapper;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class MapperConfig {

    @Bean
    public ModelMapper modelMapper() {
        ModelMapper modelMapper = new ModelMapper();

        // Setters will not be called for the null fields
        modelMapper.getConfiguration().setSkipNullEnabled(true);

        return modelMapper;
    }

}
