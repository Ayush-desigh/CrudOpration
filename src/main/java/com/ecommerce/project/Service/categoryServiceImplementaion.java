package com.ecommerce.project.Service;


import com.ecommerce.project.model.category;
import com.ecommerce.project.repositories.categoryRepositories;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class categoryServiceImplementaion  implements  categoryService{

        private List<category> categories=new ArrayList<>();
//        private Long nextId=1L;
        @Autowired
        private categoryRepositories categoryrepositories;
    @Override
    public List<category> getallCategories() {
        return categoryrepositories.findAll();
    }

    @Override
    public String deleteCategoryById(Long categoryId) {
        category category=categoryrepositories.findById(categoryId).
                orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND,"Not Found"));

           categoryrepositories.delete(category);

        return "category with categoryId :"+categoryId+"deleted Successfully";
    }

    @Override
    public void createCategory(category category) {
//        category.setCategoryId(nextId++);
        categoryrepositories.save(category);
    }

    @Override
    public category updateCategory(category category, Long categoryId) {

        category savedCategory=categoryrepositories.findById(categoryId)
                .orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND,"Not Found"));
        category.setCategoryId(categoryId);
        savedCategory=categoryrepositories.save(category);
        return savedCategory;

    }
}
