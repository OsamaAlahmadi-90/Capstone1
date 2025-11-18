package com.example.ecommerce.Service;

import com.example.ecommerce.Model.Merchant;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Locale;

@Service
public class MerchantService {
    ArrayList<Merchant> merchants = new ArrayList<>();

    public ArrayList<Merchant> getMerchants(){
        return merchants;
    }

    public void addMerchant(Merchant merchant){
        merchants.add(merchant);
    }

    public boolean updateMerchant(String id, Merchant merchant){
        for(int i = 0; i < merchants.size(); i++){
            if (merchants.get(i).getId().equals(id)){
                merchants.set(i, merchant);
                return true;
            }
        }
        return false;
    }

    public boolean deleteMerchant(String id){
        for(Merchant m : merchants){
            if(m.getId().equals(id)){
                merchants.remove(m);
                return true;
            }
        }
        return false;
    }

    public Merchant getMerchantByID(String id){
        for(Merchant m: merchants){
            if(m.getId().equals(id)){
                return m;
            }
        }
        return null;
    }


    public int getShippingDays(Merchant merchant, String region){
        if (merchant == null || region == null){
            return -1;
        }

        String r = region.toLowerCase();

        if(r.equals("riyadh")||r.equals("mecca")||r.equals("dammam")||r.equals("jedda")||r.equals("medina")){
            return 2;
        }

        if(r.equals("uae")||r.equals("kuwait")||r.equals("qatar")||r.equals("oman")||r.equals("bahrain")){
            return 5;
        }


        if(r.equals("iraq")||r.equals("jordan")||r.equals("sudan")||r.equals("libya")||r.equals("lebanon")){
            return 7;
        }

        return -1;
    }

}
