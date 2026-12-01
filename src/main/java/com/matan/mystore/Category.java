package com.matan.mystore;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "categories")
public class Category {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    long id;
    String name;
    String description = "";
    String image_url = null;
    String icon_name = null;
    int item_count = 0;
}
