package com.example.ecommerce.Controller;

import com.example.ecommerce.Api.ApiResponse;
import com.example.ecommerce.Model.Merchant;
import com.example.ecommerce.Service.MerchantService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/e-commerce/merchant")
@RequiredArgsConstructor
public class MerchantController {
    private final MerchantService merchantService;

    @GetMapping("/get")
    public ResponseEntity<?> getMerchants(){
        return ResponseEntity.status(200).body(merchantService.getMerchants());
    }

    @PostMapping("/add")
    public ResponseEntity<?> addMerchant(@RequestBody @Valid Merchant merchant, Errors errors){
        if(errors.hasErrors()){
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(message);
        }

        merchantService.addMerchant(merchant);
        return  ResponseEntity.status(200).body(new ApiResponse("Merchant has been added"));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateMerchant(@RequestBody @Valid Merchant merchant,@PathVariable String id, Errors errors){
        if(errors.hasErrors()){
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(message);
        }

        if(merchantService.updateMerchant(id,merchant)){
            return ResponseEntity.status(200).body(new ApiResponse("Merchant has been updated"));
        }

        return ResponseEntity.status(400).body(new ApiResponse("Merchant wasn't found with id: " + id));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteMerchant(@PathVariable String id){
        if (merchantService.deleteMerchant(id)){
            return ResponseEntity.status(200).body("Merchant has been deleted, id: " + id);
        }
        return ResponseEntity.status(400).body(new ApiResponse("Merchant wasn't found with id: " + id));
    }


    @GetMapping("/shipping/{merchantId}/{region}")
    public ResponseEntity<?> getShippingTime(@PathVariable String merchantId, @PathVariable String region){
        if (merchantService.getMerchantByID(merchantId)==null){
            return ResponseEntity.status(400).body(new ApiResponse("Couldn't find merchant with id: "+ merchantId));
        }

        int days = merchantService.getShippingDays(merchantService.getMerchantByID(merchantId), region);

        if(days == -1){
            return ResponseEntity.status(400).body(new ApiResponse("Merchant doesn't ship to "+ region));
        }
        return ResponseEntity.status(200).body("Shipping time to ship to: " + region + " is an about: " + days + " days");
    }
}
