package com.example.ecommerce.Service;

import com.example.ecommerce.Model.MerchantStock;
import org.springframework.stereotype.Service;

import java.util.ArrayList;

@Service
public class MerchantStockService {
    ArrayList<MerchantStock> merchantStockList = new ArrayList<>();

    public ArrayList<MerchantStock> getMerchantStocks(){
        return  merchantStockList;
    }

    public void addMerchantStock(MerchantStock merchantStock){
        merchantStockList.add(merchantStock);
    }

    public boolean updateMerchantStock(String id, MerchantStock merchantStock){
        for(int i = 0; i < merchantStockList.size(); i++){
            if (merchantStockList.get(i).getId().equals(id)){
                merchantStockList.set(i, merchantStock);
                return true;
            }
        }
        return false;
    }

    public boolean deleteMerchantStock(String id){
        for(MerchantStock m : merchantStockList){
            if(m.getId().equals(id)){
                merchantStockList.remove(m);
                return true;
            }
        }
        return false;
    }



    public MerchantStock getMerchantAndProduct(String productID, String merchantID){
        for(MerchantStock m: merchantStockList){
            if(m.getProductid().equals(productID) && m.getMerchantId().equals(merchantID)){
                return m;
            }
        }
        return null;
    }

    public boolean addStock(MerchantStock merchantStock, int amount){
        if(amount <=0){
            return false;
        }

        merchantStock.setStock(merchantStock.getStock() + amount);
        return true;
    }

}
