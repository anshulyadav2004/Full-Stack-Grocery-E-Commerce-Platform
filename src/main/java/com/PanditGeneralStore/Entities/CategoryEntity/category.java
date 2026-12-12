package com.PanditGeneralStore.Entities.CategoryEntity;

import com.PanditGeneralStore.Entities.ProductEntity.productEntity;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.Set;

@Entity
@AllArgsConstructor
@Getter
@Setter
@NoArgsConstructor
public class category {
    @Id
    @GeneratedValue (strategy = GenerationType.IDENTITY)
    private long id;

    private String name;

    private boolean active = true;

    @Column(unique = true)
    private String slug;

}
