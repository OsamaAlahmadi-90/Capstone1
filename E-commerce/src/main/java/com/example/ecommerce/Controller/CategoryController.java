package com.example.ecommerce.Controller;

import com.example.ecommerce.Api.ApiResponse;
import com.example.ecommerce.Model.Category;
import com.example.ecommerce.Service.CategoryService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/e-commerce/category")
@AllArgsConstructor
public class CategoryController {
    private final CategoryService categoryService;

    @GetMapping("/get")
    public ResponseEntity<?> getCatigories(){
        return ResponseEntity.status(200).body(categoryService.getCategories());
    }

    @PostMapping("/add")
    public ResponseEntity<?> addCategory(@RequestBody @Valid Category category, Errors errors){
        if(errors.hasErrors()){
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(message);
        }

        categoryService.addCategory(category);
        return  ResponseEntity.status(200).body(new ApiResponse("Category has been added"));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateCategory(@RequestBody @Valid Category category,@PathVariable String id, Errors errors){
        if(errors.hasErrors()){
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(message);
        }

        if(categoryService.updateCategory(id,category)){
            return ResponseEntity.status(200).body(new ApiResponse("Category has been updated"));
        }

        return ResponseEntity.status(400).body(new ApiResponse("Category wasn't found with id: " + id));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteCategory(@PathVariable String id){
        if (categoryService.deleteCategory(id)){
            return ResponseEntity.status(200).body("Category has been deleted, id: " + id);
        }
        return ResponseEntity.status(400).body(new ApiResponse("Category wasn't found with id: " + id));
    }
}
