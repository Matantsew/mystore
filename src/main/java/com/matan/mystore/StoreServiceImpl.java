package com.matan.mystore;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StoreServiceImpl implements StoreService {

    private final CategoriesRepository categoriesRepository;
    private final ProductsRepository productsRepository;

    StoreServiceImpl(CategoriesRepository categoriesRepository, ProductsRepository productsRepository) {
        this.categoriesRepository = categoriesRepository;
        this.productsRepository = productsRepository;
    }

    @Override
    public List<Category> getAllCategories() {
        return categoriesRepository.findAll();
    }

    @Override
    public List<Product> getAllProducts() {
        return productsRepository.findAll();
    }

    @Override
    public List<Product> getProductsByCategoryId(long categoryId) {
        return productsRepository.findByCategoryId(categoryId);
    }


}
