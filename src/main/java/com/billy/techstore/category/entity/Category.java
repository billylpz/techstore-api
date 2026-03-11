package com.billy.techstore.category.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import com.billy.techstore.shared.entity.BaseEntity;


@Getter
@Setter
@Entity
@Table(name = "categories")
public class Category extends BaseEntity{
    public Category(){
    }

}