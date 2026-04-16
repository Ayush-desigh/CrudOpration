package com.ecommerce.project.Service;

import com.ecommerce.project.model.category;

import java.util.List;

public interface categoryService  {

    List<category> getallCategories();
    void createCategory(category category);
    String deleteCategoryById(Long categoryId);

    category updateCategory(category category, Long categoryId);
}
