package com.example.ecommerce.Service;

import com.example.ecommerce.Model.Category;
import org.springframework.stereotype.Service;

import java.util.ArrayList;

@Service
public class CategoryService {
    ArrayList<Category> categoriesList = new ArrayList<>();

    public ArrayList<Category> getCategories(){
        return categoriesList;
    }

    public void addCategory(Category category){
        categoriesList.add(category);
    }


    public boolean updateCategory(String id, Category category){
        for (int i = 0; i< categoriesList.size(); i++){
            if (categoriesList.get(i).getId().equals(id)){
                categoriesList.set(i, category);
                return true;
            }
        }
        return false;
    }

    public boolean deleteCategory(String id){
        for(Category c: categoriesList){
            if (c.getId().equals(id)){
                categoriesList.remove(c);
                return true;
            }
        }
        return false;
    }



}
