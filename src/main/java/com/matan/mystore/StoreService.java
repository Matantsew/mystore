package com.matan.mystore;

import java.util.List;

public interface StoreService {
    public List<Category> getAllCategories();

    public List<Product> getAllProducts();

    public List<Product> getProductsByCategoryId(long categoryId);
}
