package com.PanditGeneralStore.Controllers.AdminController;

import com.PanditGeneralStore.Accessories.SlugGenerateor;
import com.PanditGeneralStore.Entities.CategoryEntity.category;
import com.PanditGeneralStore.Entities.ProductEntity.productEntity;
import com.PanditGeneralStore.Repository.CategoryRepo.categoryRep;
import com.PanditGeneralStore.Services.CategroyService.categoryService;
import com.PanditGeneralStore.Services.PoductService.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Controller
@RequestMapping("/admin/inventory")
public class InventoryController {

    private categoryService categoryService;
    @Autowired
    private ProductService productService;
    public InventoryController( categoryService categoryService,ProductService productService) {
        this.productService = productService;
        this.categoryService = categoryService;
    }
    /* Category Controllers */
    @ResponseBody
    @PostMapping ("/addCategory")
    public Map<String, Object> addCategory(@RequestParam String name ){

        category category = new category();
        category.setName(name);
        category.setSlug(SlugGenerateor.generateSlug(name));
         category savedcategory = categoryService.addCategory(category);

         Map<String,Object> response = new HashMap<>();
         response.put("success",true);
         response.put("message","Category added successfully");
         Map<String,Object > categoryData = new HashMap<>();
         categoryData.put("id",savedcategory.getId());
         categoryData.put("name",category.getName());
         categoryData.put("slug",savedcategory.getSlug());
         response.put("category",categoryData);


          return response;

    }

    @ResponseBody
    @PostMapping("/deleteCategory")
    public Map<String,Object> deleteCategory(@RequestParam Long id){
        categoryService.deleteCategory(id);
        Map<String,Object> response = new HashMap<>();
        response.put("success",true);
        response.put("message","Category deleted successfully");
        return response;
    }

    @ResponseBody
    @PostMapping("/updateCategory")
    public Map<String,Object> updateCategory(@RequestParam Long id,@RequestParam String name){
            category category = categoryService.updateCategory(id, name);
            Map<String,Object> response = new HashMap<>();
            response.put("success",true);
            response.put("message","Category updated successfully");
            response.put("category",category);
            return response;

    }



 /* Product Controller */

     @ResponseBody
    @PostMapping("/additem")
    public Map<String,Object> addProduct(@RequestParam String name,@RequestParam String weight,@RequestParam int mrp,@RequestParam double price ,@RequestParam int stock ,@RequestParam String description,@RequestParam long category){

        category categoryy = categoryService.findById(category);

        productEntity product = new productEntity();
        product.setName(name);
        product.setPrice(price);
        product.setOriginalPrice((double) mrp);
        product.setStock(stock);
        product.setDescription(description);
        product.setCategoryName(categoryy.getName());
        product.setWeight(weight);
       productEntity savedEntity  =  productService.addProduct(product);
        Map<String,Object> response = new HashMap<>();
        response.put("success",true);
        response.put("message","Product added successfully");
        response.put("product",savedEntity);
        return response;



    }




    @ResponseBody
    @PostMapping("/updateStock")
   public Map<String,Object> updateProduct(@RequestParam long productId,@RequestParam int stockQty){

         Map<String,Object> response = new HashMap<>();
         productEntity productEntity = productService.getProductIndividual(productId);
         productEntity.setStock(stockQty);
         productService.addProduct(productEntity);
         response.put("success",true);
         response.put("message","Stock Change Successfully");
         return response;


    }
    @ResponseBody
    @PostMapping("/deleteProduct/{id}")
    public Map<String,Object> deleteProduct(@PathVariable long id){
        productService.deleteProductById(id);
        Map<String,Object> response = new HashMap<>();
        response.put("success",true);
        response.put("message","Product deleted successfully");
        return response;

    }


}
