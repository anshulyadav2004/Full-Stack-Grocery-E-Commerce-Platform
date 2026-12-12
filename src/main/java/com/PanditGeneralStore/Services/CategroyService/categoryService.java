package com.PanditGeneralStore.Services.CategroyService;

import com.PanditGeneralStore.Entities.CategoryEntity.category;
import com.PanditGeneralStore.Repository.CategoryRepo.categoryRep;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;
import java.util.Optional;

@Service
public class categoryService {

    private categoryRep categoryRep;
    public categoryService(categoryRep categoryRep) {
        this.categoryRep = categoryRep;
    }

    public List<category> findByActiveTrue(){
        return categoryRep.findByActiveTrue();
    }
    public category addCategory(category category) {
        return categoryRep.save(category);
    }

    public List<category> getCategories() {
        return categoryRep.findAll();
    }

   public Optional<category> findByName(String name) {
        return categoryRep.findByName(name);
    }

     public void  deleteCategory(@RequestParam Long id){
        categoryRep.deleteById(id);
     }
     public category updateCategory(@RequestParam Long id,@RequestParam String name){
        category category = categoryRep.findById(id).get();
         category.setName(name);
         return categoryRep.save(category);

     }

    public category findById(long categoryid) {
        return categoryRep.findById(categoryid).get();
    }
}
