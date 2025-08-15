package com.task.User_Task.service;

import com.task.User_Task.entity.Category;

import java.util.List;

public interface CategoryService {

    // Save operation
    Category saveCategory(Category category);

    // Read operation
    List<Category> fetchCategoryList();

    // Update operation
    Category updateCategory(Category category,
                    Long category_id);

    // Delete operation
    void deleteCategoryById(Long category_id);
}