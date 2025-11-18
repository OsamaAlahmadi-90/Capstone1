package com.example.ecommerce.Controller;

import com.example.ecommerce.Api.ApiResponse;
import com.example.ecommerce.Model.MerchantStock;
import com.example.ecommerce.Service.MerchantService;
import com.example.ecommerce.Service.MerchantStockService;
import com.example.ecommerce.Service.ProductService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/e-commerce/merchant-stock")
@RequiredArgsConstructor
public class MerchantStockController {
    private final MerchantStockService merchantStockService;
    private final ProductService productService;
    private final MerchantService merchantService;

    @GetMapping("/get")
    public ResponseEntity<?> getMerchantStocks(){
        return ResponseEntity.status(200).body(merchantStockService.getMerchantStocks());
    }

    @PostMapping("/add")
    public ResponseEntity<?> addMerchant(@RequestBody @Valid MerchantStock merchantStock, Errors errors){
        if(errors.hasErrors()){
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(message);
        }

        merchantStockService.addMerchantStock(merchantStock);
        return  ResponseEntity.status(200).body(new ApiResponse("MerchantStock has been added"));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateMerchantStock(@RequestBody @Valid MerchantStock merchantStock,@PathVariable String id, Errors errors){
        if(errors.hasErrors()){
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(message);
        }

        if(merchantStockService.updateMerchantStock(id,merchantStock)){
            return ResponseEntity.status(200).body(new ApiResponse("MerchantStock has been updated"));
        }

        return ResponseEntity.status(400).body(new ApiResponse("MerchantStock wasn't found with id: " + id));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteMerchantStock(@PathVariable String id){
        if (merchantStockService.deleteMerchantStock(id)){
            return ResponseEntity.status(200).body("MerchantStock has been deleted, id: " + id);
        }
        return ResponseEntity.status(400).body(new ApiResponse("MerchantStock wasn't found with id: " + id));
    }


    @PutMapping("/add-stock/{productId}/{merchantId}/{amount}")
    public ResponseEntity<?> addStock(@PathVariable String productId, @PathVariable String merchantId, @PathVariable int amount){
        if(productService.getProductBtId(productId) == null){
            return ResponseEntity.status(400).body(new ApiResponse("Couldn't find product with id: " + productId));
        }

        if(merchantService.getMerchantByID(merchantId) == null){
            return ResponseEntity.status(400).body(new ApiResponse("Couldn't find Merchant with id: " + merchantId));
        }

        if(merchantStockService.getMerchantAndProduct(productId, merchantId) == null){
            return ResponseEntity.status(400).body(new ApiResponse("Merchant does have this product"));
        }

       if(!merchantStockService.addStock(merchantStockService.getMerchantAndProduct(productId, merchantId), amount)){
           return ResponseEntity.status(400).body(new ApiResponse("Amount must be more than 0"));
       }

        return ResponseEntity.status(200).body(new ApiResponse("Stock has been updated"));
    }


}
