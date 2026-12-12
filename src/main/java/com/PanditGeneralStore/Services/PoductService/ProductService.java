package com.PanditGeneralStore.Services.PoductService;

import com.PanditGeneralStore.Entities.ProductEntity.productEntity;
import com.PanditGeneralStore.Repository.ProdcutRepo.productRepo;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {

    private productRepo productRepo;
    public ProductService(productRepo productRepo) {
        this.productRepo = productRepo;
    }

    public List<productEntity> getProducts() {
        List<productEntity> products = productRepo.findAll();
        return  products;
    }
    public productEntity getProductIndividual(long id){
        return productRepo.getReferenceById(id);
    }

    public productEntity addProduct(productEntity product) {

       return productRepo.save(product);
    }


    public void deleteProductById(long id) {
        productRepo.deleteById(id);
    }
}
