package com.example.SimpleProductInventoryAPI.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

// Local Imports
import com.example.SimpleProductInventoryAPI.entities.ProductEntity;

public interface ProductRepository extends JpaRepository<ProductEntity, Long> {}
