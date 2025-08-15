package com.task.User_Task.service.impl;

import com.task.User_Task.entity.Category;
import com.task.User_Task.repository.CategoryRepository;
import com.task.User_Task.service.CategoryService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CategoryServiceImpl implements CategoryService {

    private final CategoryRepository categoryRepository;

    public CategoryServiceImpl(CategoryRepository categoryRepository) {
        this.categoryRepository = categoryRepository;
    }

    @Override
    public Category saveCategory(Category category) {
        return categoryRepository.save(category);
    }

    @Override
    public List<Category> fetchCategoryList() {
        return categoryRepository.findAll();
    }

    @Override
    public Category updateCategory(Category category, Long category_id) {
        return null;
    }

    @Override
    public void deleteCategoryById(Long category_id) {

    }
}
