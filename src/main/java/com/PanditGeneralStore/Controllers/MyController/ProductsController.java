package com.PanditGeneralStore.Controllers.MyController;

import com.PanditGeneralStore.Services.PoductService.ProductService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

    @Controller
    @RequestMapping
    public class ProductsController {

        private final ProductService productService;

        public ProductsController(ProductService productService) {
            this.productService = productService;
        }

        @GetMapping("/products")
        public String showProducts(
                @RequestParam(name = "category", required = false, defaultValue = "all") String category,
                Model model) {

            if ("all".equalsIgnoreCase(category)) {
              //  model.addAttribute("products", productService.getAllProducts());
            } else {
               //  model.addAttribute("products", productService.getProductsByCategory(category));
            }

            model.addAttribute("selectedCategory", category);
            return "products";
        }
    }

