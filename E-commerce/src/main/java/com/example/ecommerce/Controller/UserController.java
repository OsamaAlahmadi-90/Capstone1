package com.example.ecommerce.Controller;

import com.example.ecommerce.Api.ApiResponse;
import com.example.ecommerce.Model.MerchantStock;
import com.example.ecommerce.Model.User;
import com.example.ecommerce.Service.MerchantService;
import com.example.ecommerce.Service.MerchantStockService;
import com.example.ecommerce.Service.ProductService;
import com.example.ecommerce.Service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/e-commerce/user")
@RequiredArgsConstructor
public class UserController {
    private final UserService userService;
    private final ProductService productService;
    private final MerchantService merchantService;
    private final MerchantStockService merchantStockService;

    @GetMapping("/get")
    public ResponseEntity<?> getUsers() {
        return ResponseEntity.status(200).body(userService.getUsers());
    }

    @PostMapping("/add")
    public ResponseEntity<?> addUser(@RequestBody @Valid User user, Errors errors) {
        if (errors.hasErrors()) {
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(message);
        }

        userService.addUser(user);
        return ResponseEntity.status(200).body(new ApiResponse("User has been added"));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateUser(@RequestBody @Valid User user, @PathVariable String id, Errors errors) {
        if (errors.hasErrors()) {
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(message);
        }

        if (userService.updateUser(id, user)) {
            return ResponseEntity.status(200).body(new ApiResponse("User has been updated"));
        }

        return ResponseEntity.status(400).body(new ApiResponse("User wasn't found with id: " + id));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteUser(@PathVariable String id) {
        if (userService.deleteUser(id)) {
            return ResponseEntity.status(200).body("User has been deleted, id: " + id);
        }
        return ResponseEntity.status(400).body(new ApiResponse("user wasn't found with id: " + id));
    }

    @PutMapping("/buy/{userId}/{productId}/{merchantId}")
    public ResponseEntity<?> buyProduct(@PathVariable String userId, @PathVariable String productId, @PathVariable String merchantId) {
        if (userService.getUserById(userId) == null) {
            return ResponseEntity.status(400).body(new ApiResponse("couldn't find user by id: " + userId));
        }
        if (productService.getProductBtId(productId) == null) {
            return ResponseEntity.status(400).body(new ApiResponse("couldn't find product by id: " + productId));
        }
        if (merchantService.getMerchantByID(merchantId) == null) {
            return ResponseEntity.status(400).body(new ApiResponse("couldn't find user by id: " + merchantId));
        }
        if (merchantStockService.getMerchantAndProduct(productId, merchantId) == null) {
            return ResponseEntity.status(400).body(new ApiResponse("Merchant doesn't have product in stock"));
        }

        if (!userService.buyProduct(userService.getUserById(userId), productService.getProductBtId(productId), merchantStockService.getMerchantAndProduct(productId, merchantId))) {
            return ResponseEntity.status(400).body(new ApiResponse("Stock is empty or not enough balance"));
        }

        return ResponseEntity.status(200).body(new ApiResponse("Product has been purchased"));
    }

    @PutMapping("/buy-discount/{userId}/{productId}/{merchantId}/{discount}")
    public ResponseEntity<?> buyProductByDiscount(@PathVariable String userId, @PathVariable String productId, @PathVariable String merchantId, @PathVariable String discount) {
        if (userService.getUserById(userId) == null) {
            return ResponseEntity.status(400).body(new ApiResponse("couldn't find user by id: " + userId));
        }
        if (productService.getProductBtId(productId) == null) {
            return ResponseEntity.status(400).body(new ApiResponse("couldn't find product by id: " + productId));
        }
        if (merchantService.getMerchantByID(merchantId) == null) {
            return ResponseEntity.status(400).body(new ApiResponse("couldn't find user by id: " + merchantId));
        }
        if (merchantStockService.getMerchantAndProduct(productId, merchantId) == null) {
            return ResponseEntity.status(400).body(new ApiResponse("Merchant doesn't have product in stock"));
        }

        if (!userService.buyByDiscount(userService.getUserById(userId), productService.getProductBtId(productId), merchantStockService.getMerchantAndProduct(productId, merchantId), discount)) {
            return ResponseEntity.status(400).body(new ApiResponse("Stock is empty or not enough balance or invalid code"));
        }

        return ResponseEntity.status(200).body(new ApiResponse("Product has been purchased with discount code: " + discount));
    }


    @PutMapping("/redeem/{userId}/{giftCardCode}")
    public  ResponseEntity<?> redeemGiftCard(@PathVariable String userId, @PathVariable String giftCardCode){
        if (userService.getUserById(userId) == null ){
            return ResponseEntity.status(400).body(new ApiResponse("couldn't find user by id: " + userId));
        }

        if (!userService.redeemGiftCard(userService.getUserById(userId), giftCardCode)){
            return ResponseEntity.status(400).body(new ApiResponse("Invalid Gift card code"));
        }

        return ResponseEntity.status(200).body(new ApiResponse("Gift card has been redeemed, balance: " + userService.getUserById(userId).getBalance()));
    }

    @PutMapping("/refund/{userId}/{productId}/{merchantId}")
    public ResponseEntity<?> refundProduct(@PathVariable String userId, @PathVariable String productId, @PathVariable String merchantId){
        if (userService.getUserById(userId) == null) {
            return ResponseEntity.status(400).body(new ApiResponse("couldn't find user by id: " + userId));
        }
        if (productService.getProductBtId(productId) == null) {
            return ResponseEntity.status(400).body(new ApiResponse("couldn't find product by id: " + productId));
        }
        if (merchantService.getMerchantByID(merchantId) == null) {
            return ResponseEntity.status(400).body(new ApiResponse("couldn't find user by id: " + merchantId));
        }
        if (merchantStockService.getMerchantAndProduct(productId, merchantId) == null) {
            return ResponseEntity.status(400).body(new ApiResponse("Merchant doesn't have product in stock"));
        }

        if(!userService.refundProduct(userService.getUserById(userId), productService.getProductBtId(productId), merchantStockService.getMerchantAndProduct(productId,merchantId))){
            return ResponseEntity.status(400).body(new ApiResponse("Invalid refund"));
        }
        return ResponseEntity.status(200).body(new ApiResponse("Refund completed"));
    }




}
