package com.thomas.ecommerce.model;

import jakarta.persistence.*;
import lombok.*;

@Getter
@Setter 
@Entity
@Table(name = "products")
@NoArgsConstructor
@AllArgsConstructor
public class Product {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    private String description;

    private Double price;

    private boolean active = true;
}
