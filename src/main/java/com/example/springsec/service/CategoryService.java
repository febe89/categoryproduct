package com.example.springsec.service;

import com.example.springsec.entity.Category;
import com.example.springsec.payload.CategoryDTO;
import com.example.springsec.payload.CategoryResponse;

import java.util.List;

public interface CategoryService {
    CategoryDTO createCategory(CategoryDTO categoryDTO);

    CategoryResponse getAllCategories(Integer pageNumber, Integer pageSize,String sortBy,String sortOder);

    CategoryDTO updateCategory(Long categoryId, CategoryDTO categoryDTO);

    CategoryDTO deleteCategory(Long categoryId);
}
