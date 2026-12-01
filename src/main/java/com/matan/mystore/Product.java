package com.matan.mystore;

import jakarta.persistence.*;
import lombok.Data;

import java.math.BigDecimal;
import java.util.List;

@Data
@Entity
@Table(name = "products")
public class Product {
    @Id
    long id;
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    long categoryId;
    String name;
    String description;
    BigDecimal price;
    BigDecimal originalPrice;
    double rating;
    double reviewCount;
    String imageUrl;
    boolean isAvailable;
    List<String> tags;
}
