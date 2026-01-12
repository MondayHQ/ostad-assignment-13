package com.example.SimpleProductInventoryAPI.dto;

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
public class ProductDto {

    private Long id;

    @NotBlank(message = "Product name is required", groups = {OnProductCreate.class, OnProductUpdate.class})
    private String name;

    @NotBlank(message = "Product description is required", groups = OnProductUpdate.class)
    @Size(
            min = 1,
            max = 50,
            message = "Product description must not exceed 50 characters",
            groups = {OnProductCreate.class, OnProductUpdate.class}
    )
    @Pattern(
            regexp = "^$|\\S+.*",
            message = "Description can not be blank",
            groups = {OnProductCreate.class, OnProductUpdate.class}
    )
    private String description;

    @NotBlank(message = "Product sku is required", groups = {OnProductCreate.class, OnProductUpdate.class})
    private String sku;

    @NotNull(message = "Product price is required", groups = {OnProductCreate.class, OnProductUpdate.class})
    @Positive(
            message = "Product price can not be a negative value",
            groups = {OnProductCreate.class, OnProductUpdate.class}
    )
    private Double price;

    @NotNull(message = "Product quantity is required", groups = {OnProductCreate.class, OnProductUpdate.class})
    @Min(
            value = 0,
            message = "Product quantity can not be a negative value",
            groups = {OnProductCreate.class, OnProductUpdate.class}
    )
    private Integer quantity;

    @NotNull(message = "Product status is required", groups = {OnProductCreate.class, OnProductUpdate.class})
    @Enumerated(EnumType.STRING)
    private ProductStatus status;

}
