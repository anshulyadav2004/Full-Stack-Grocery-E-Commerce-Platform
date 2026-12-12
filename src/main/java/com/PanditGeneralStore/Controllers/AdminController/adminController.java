package com.PanditGeneralStore.Controllers.AdminController;

import com.PanditGeneralStore.Entities.CategoryEntity.category;
import com.PanditGeneralStore.Services.CategroyService.categoryService;
import com.PanditGeneralStore.Services.PoductService.ProductService;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@Controller
@RequestMapping("/admin")
public class adminController {
    private categoryService categoryService;
    private ProductService  productService;
    public adminController(categoryService categoryService, ProductService productService) {
        this.categoryService = categoryService;
        this.productService = productService;

    }

    @GetMapping("/home")
    public String home(Model
                       model){
        model.addAttribute("categories",categoryService.findByActiveTrue());
        model.addAttribute("inventoryList",productService.getProducts() );


        return "AdminShit/admin-dashboard";
    }

    @ResponseBody
    @PostMapping("/store/toggle-status")
    public Map<String,Object> storeStatus(Model model){

        model.addAttribute("storeOpen",);
        Map<String,Object> storeOpen = new HashMap<>();
        storeOpen.put("status",true);
        return storeOpen;
    }
}
