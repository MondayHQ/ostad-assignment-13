package com.example.SimpleProductInventoryAPI.entities;

import lombok.Data;
import lombok.Builder;
import jakarta.persistence.*;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import jakarta.validation.constraints.*;

// Local Imports
import com.example.SimpleProductInventoryAPI.enums.ProductStatus;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Entity(name = "products")
public class ProductEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    private String name;

    @Size(min = 1, max = 50)
    @Pattern(regexp = "^$|\\S+.*", message = "Description can not be blank")
    private String description;

    @NotBlank
    private String sku;

    @NotNull
    @Positive
    private Double price;

    @NotNull
    @Min(0)
    private Integer quantity;

    @NotNull
    @Enumerated(EnumType.STRING)
    private ProductStatus status;

}
