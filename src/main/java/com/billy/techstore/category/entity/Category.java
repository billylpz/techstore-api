package com.billy.techstore.category.entity;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;


@Data
@Entity
@Table(name = "categories")
public class Category {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false)
    private Boolean active;

    @Column(nullable = false)
    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;

    // @OneToMany(mappedBy = "category")
    // @JsonIgnoreProperties({"category"})
    // private List<Product> products;

    public Category(){
        // this.products=new ArrayList<>();
    }

    @PrePersist
    private void prePersist(){
        this.createdAt= LocalDateTime.now();
        this.active=true;
    }

}