package com.example.ecommerce.Model;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class Product {

    @NotEmpty(message = "id must not empty")
    private String id;

    @NotEmpty(message = "name must not empty")
    @Size(min = 4, message = "Name must be more than 3 characters")
    private String name;

    @NotNull(message = "price must not empty")
    @Positive(message = "price must be positive")
    private Double price;

    @NotNull(message = "Category id must not empty")
    private String categoryID;
}
