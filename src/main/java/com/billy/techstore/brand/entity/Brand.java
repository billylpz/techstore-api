package com.billy.techstore.brand.entity;

import com.billy.techstore.shared.entity.BaseEntity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;



@Getter
@Setter
@Entity
@Table(name = "brands")
public class Brand  extends BaseEntity{

    public Brand() {
    }

}
