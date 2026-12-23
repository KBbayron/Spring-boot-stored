package com.example.store.service;

import com.example.store.dto.response.CategoryResponse;
import com.example.store.entity.Category;
import com.example.store.mapper.CategoryMapper;
import com.example.store.repository.CategoryRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service 
public class CategoryService {

    private final CategoryRepository categoryRepository;
    private final CategoryMapper categoryMapper; 

    public CategoryService(CategoryRepository categoryRepository, CategoryMapper categoryMapper) {
        this.categoryRepository = categoryRepository;
        this.categoryMapper = categoryMapper;
    }

    @Transactional(readOnly = true) 
    public List<CategoryResponse> getAllCategoriesWithProducts() {
        List<Category> categories = categoryRepository.findAll();
        
        return categories.stream()
                .map(categoryMapper::toDto)
                .collect(Collectors.toList());
    }
}