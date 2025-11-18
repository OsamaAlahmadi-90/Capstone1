package com.example.ecommerce.Model;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class MerchantStock {

    @NotEmpty(message = "id must not empty")
    private String id;

    @NotEmpty(message = "productid must not empty")
    private String productid;

    @NotEmpty(message = "merchantId must not empty")
    private String merchantId;

    @NotNull(message = "Stock cannot be null")
    @Min(value = 11, message = " value must be more than 10 at the start")
    private Integer stock;


}