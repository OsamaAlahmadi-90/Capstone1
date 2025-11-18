package com.example.ecommerce.Service;

import com.example.ecommerce.Model.MerchantStock;
import com.example.ecommerce.Model.Product;
import com.example.ecommerce.Model.User;
import org.springframework.stereotype.Service;

import java.util.ArrayList;

@Service
public class UserService {
    ArrayList<User> users = new ArrayList<>();

    public ArrayList<User> getUsers(){
        return  users;
    }

    public void addUser(User user){
        users.add(user);
    }

    public boolean updateUser(String id, User user){
        for(int i = 0; i < users.size(); i++){
            if (users.get(i).getId().equals(id)){
                users.set(i, user);
                return true;
            }
        }
        return false;
    }


    public boolean deleteUser(String id){
        for(User u : users){
            if(u.getId().equals(id)){
                users.remove(u);
                return true;
            }
        }
        return false;
    }

    public User getUserById(String id){
        for(User u : users){
            if(u.getId().equals(id)){
                return u;
            }
        }
        return null;
    }

    public boolean buyProduct(User user, Product product, MerchantStock merchantStock){

        if(merchantStock.getStock() <= 0){
            return false;
        }

        if(user.getBalance() < product.getPrice() ){
            return false;
        }

        merchantStock.setStock(merchantStock.getStock() - 1);
        user.setBalance(user.getBalance() - product.getPrice());

        return true;
    }

    public boolean buyByDiscount(User user, Product product, MerchantStock merchantStock, String discount){

        if(merchantStock.getStock() <= 0){
            return false;
        }

        double discountPercent;

        if(discount.equalsIgnoreCase("nov15")){
            discountPercent = 0.15;
        } else if (discount.equalsIgnoreCase("nov50")) {
            discountPercent = 0.50;
        }else if (discount.equalsIgnoreCase("nov70")){
            discountPercent = 0.70;
        } else {
            return false;
        }


        double discountedPrice = product.getPrice() * ( 1 - discountPercent);

        if(user.getBalance() < discountedPrice ){
            return false;
        }

        merchantStock.setStock(merchantStock.getStock() - 1);
        user.setBalance(user.getBalance() - discountedPrice);

        return true;
    }


    public boolean redeemGiftCard(User user, String giftCardCode){

        if(giftCardCode == null || giftCardCode.length() != 16 ){
            return false;
        }

        double amount = 0;

        if(giftCardCode.startsWith("0005")){
            amount = 5;
        }else if (giftCardCode.startsWith("0010")){
            amount = 10;
        }else if (giftCardCode.startsWith("0020")){
            amount = 20;
        }else if (giftCardCode.startsWith("0030")){
            amount = 30;
        }else if (giftCardCode.startsWith("0050")){
            amount = 50;
        }else if (giftCardCode.startsWith("0060")){
            amount = 60;
        }else if (giftCardCode.startsWith("0080")){
            amount = 80;
        }else if (giftCardCode.startsWith("0100")){
            amount = 100;
        }else if (giftCardCode.startsWith("0200")){
            amount = 200;
        }else if (giftCardCode.startsWith("0500")){
            amount = 500;
        }else if (giftCardCode.startsWith("1000")){
            amount = 1000;
        }else{
        return false;
        }

        user.setBalance(user.getBalance() + amount);
        return true;
    }

    public boolean refundProduct(User user, Product product, MerchantStock merchantStock){
        if(product.getPrice() <= 0){
            return false;
        }

        merchantStock.setStock(merchantStock.getStock() + 1);

        user.setBalance(user.getBalance() + product.getPrice());

        return true;
    }

}
