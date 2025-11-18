package com.example.ecommerce.Service;

import com.example.ecommerce.Model.Product;
import org.springframework.stereotype.Service;

import java.util.ArrayList;

@Service
public class ProductService {
    ArrayList<Product> products = new ArrayList<>();

    public ArrayList<Product> getProducts(){
        return products;
    }

    public void addProduct(Product product){
        products.add(product);
    }

    public boolean updateProduct(String id, Product product){
        for(int i = 0; i < products.size(); i++){
            if (products.get(i).getId().equals(id)){
                products.set(i,product);
                return true;
            }
        }
        return false;
    }

    public boolean deleteProduct(String id){
        for(Product p: products){
            if(p.getId().equals(id)){
                products.remove(p);
                return true;
            }
        }
        return false;
    }

    public Product getProductBtId (String id){
        for (Product p : products){
            if(p.getId().equals(id)){
                return p;
            }
        }
        return null;
    }


    public ArrayList<Product> SearchByKeyWord(String keyword){
        ArrayList<Product> productsByKeyword = new ArrayList<>();

        for (Product p: products) {
            if(p.getName().toLowerCase().contains(keyword.toLowerCase())){
                productsByKeyword.add(p);
            }
        }
        return productsByKeyword;
    }

}
