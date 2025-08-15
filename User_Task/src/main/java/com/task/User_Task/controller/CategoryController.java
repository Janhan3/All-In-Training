package com.task.User_Task.controller;

import com.task.User_Task.entity.Category;
import com.task.User_Task.service.impl.CategoryServiceImpl;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@RestController
@RequestMapping("/api/v1/category")
public class CategoryController {

    private final CategoryServiceImpl categoryService;

    public CategoryController(CategoryServiceImpl categoryService) {
        this.categoryService = categoryService;
    }

    @GetMapping("/getAll")
    public List<Category> getCategories() {
        return categoryService.fetchCategoryList();
    }

    @PostMapping("/add")
    public ResponseEntity<Category> create(@RequestBody Category category) {
        Category savedCategory = categoryService.saveCategory(category);
        return  new ResponseEntity<>(savedCategory, HttpStatus.CREATED);
    }
}
