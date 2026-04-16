package com.ecommerce.project.controller;


import com.ecommerce.project.Service.categoryService;
import com.ecommerce.project.model.category;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.ArrayList;
import java.util.List;

@RestController
public class categoryController {

@Autowired
private categoryService categoryservice;

    @GetMapping("/api/public/categories")
    public ResponseEntity<List<category>> getallCategories()
    {
        List<category> categories=categoryservice.getallCategories();
        return new ResponseEntity<>(categories,HttpStatus.OK);
    }

    @PostMapping("/api/public/categories")
    public ResponseEntity<String> crateCategory(@RequestBody category category)
    {
        categoryservice.createCategory(category);
        return new ResponseEntity<>("Category AddedSuccessful",HttpStatus.CREATED);
    }

    @DeleteMapping("/api/admin/categories/{categoryId}")
    public ResponseEntity deleteByCategoryId( @PathVariable Long categoryId)
    {
        try {
            String status = categoryservice.deleteCategoryById(categoryId);
            return new ResponseEntity<>(status, HttpStatus.OK);
        }
        catch(ResponseStatusException e)
        {
            return  new ResponseEntity<>(e.getReason(),e.getStatusCode());
        }
    }

    @PutMapping("/api/public/categories/{categoryId}")
    public ResponseEntity<String> updateCategory(@RequestBody category category,@PathVariable Long categoryId)
    {
        try
        {
            category saveCategory=categoryservice.updateCategory(category,categoryId);
            return  new ResponseEntity<>("Category With id :"+categoryId,HttpStatus.OK);

        }catch (ResponseStatusException e)
        {
            return new ResponseEntity<>(e.getReason(),e.getStatusCode());
        }
    }
}
