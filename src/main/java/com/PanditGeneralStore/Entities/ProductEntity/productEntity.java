package com.PanditGeneralStore.Entities.ProductEntity;


import com.PanditGeneralStore.Entities.CategoryEntity.category;
import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
@Table(name="Products")
public class productEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

   private String categoryName;
    private String weight;
    private Double price;
    private Double originalPrice;


    private int  stock ;
    private String description;





}
