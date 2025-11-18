package com.example.ecommerce.Model;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class Category {

    @NotEmpty(message = "id must not empty")
    private String id;

    @NotEmpty(message = "Name must not empty")
    @Size(min = 4, message = "Name must be more than 3 characters")
    private String name;

}
