package com.nontech.ecom.services;

import com.nontech.ecom.models.Category;
import com.nontech.ecom.payloads.CategoryDTO;
import com.nontech.ecom.payloads.CategoryResponse;

import java.util.List;

public interface CategoryService {

    CategoryResponse getAllCategories(Integer pageNumber, Integer pageSize,String sortBy, String sortOrder);

    CategoryDTO createCategory(CategoryDTO categoryDTO);

    CategoryDTO deleteCategory(Long categoryId);

    CategoryDTO updateCategory(CategoryDTO categoryDTO, Long categoryId);
}
