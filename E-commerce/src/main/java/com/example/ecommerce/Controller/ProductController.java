package com.example.ecommerce.Controller;

import com.example.ecommerce.Api.ApiResponse;
import com.example.ecommerce.Model.Product;
import com.example.ecommerce.Service.ProductService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("api/v1/e-commerce/product")
@RequiredArgsConstructor
public class ProductController {
    private final ProductService productService;


    @GetMapping("/get")
    public ResponseEntity<?> getProducts(){
        return ResponseEntity.status(200).body(productService.getProducts());
    }

    @PostMapping("/add")
    public ResponseEntity<?> addProduct(@RequestBody @Valid Product product, Errors errors){
        if(errors.hasErrors()){
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(message);
        }

        productService.addProduct(product);
        return  ResponseEntity.status(200).body(new ApiResponse("Product has been added"));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateProduct(@RequestBody @Valid Product product,@PathVariable String id, Errors errors){
        if(errors.hasErrors()){
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(message);
        }

        if(productService.updateProduct(id,product)){
            return ResponseEntity.status(200).body(new ApiResponse("Product has been updated"));
        }

        return ResponseEntity.status(400).body(new ApiResponse("Product wasn't found with id: " + id));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteProduct(@PathVariable String id){
        if (productService.deleteProduct(id)){
            return ResponseEntity.status(200).body("Product has been deleted, id: " + id);
        }
        return ResponseEntity.status(400).body(new ApiResponse("Product wasn't found with id: " + id));
    }

    @GetMapping("/search-by-keyword/{keyword}")
    public ResponseEntity<?> SearchProductByKeyWord(@PathVariable String keyword){

        if(productService.SearchByKeyWord(keyword).isEmpty()){
            return ResponseEntity.status(400).body(new ApiResponse("Couldn't find products with keyword:" + keyword));
        }

        return ResponseEntity.status(200).body(productService.SearchByKeyWord(keyword));
    }


}
