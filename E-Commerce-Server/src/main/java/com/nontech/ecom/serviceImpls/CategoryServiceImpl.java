/**
 * Created By Arun Singh
 * Date:23-08-2025
 * Time:07:46
 * Project Name:Embark-X
 */

package com.nontech.ecom.serviceImpls;

import com.nontech.ecom.exceptions.APIException;
import com.nontech.ecom.exceptions.ResourceNotFoundException;
import com.nontech.ecom.models.Category;
import com.nontech.ecom.repositories.CategoryRepository;
import com.nontech.ecom.services.CategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class CategoryServiceImpl implements CategoryService {

    @Autowired
    private CategoryRepository categoryRepository;

    @Override
    public List<Category> getAllCategories() {
        List<Category> categories = categoryRepository.findAll();
        if(categories.isEmpty()){
            throw new APIException("No category created till now!");
        }
        return categories;
    }

    @Override
    public void createCategory(Category category) {
        Category savedCategoryName = categoryRepository.findByCategoryName(category.getCategoryName());
        if(savedCategoryName!=null){
            throw new APIException("Category with the name "+category.getCategoryName()+ " already exists!");
        }
        categoryRepository.save(category);
    }

    @Override
    public String deleteCategory(Long categoryId) {

        Category category = categoryRepository.findById(categoryId).orElseThrow(() ->
                new ResourceNotFoundException("Category", "categoryId", categoryId));

        categoryRepository.delete(category);
        return "Category with categoryId: " + categoryId + " deleted successfully";
    }

    @Override
    public Category updateCategory(Category category, Long categoryId) {
        Category savedCategory = categoryRepository.findById(categoryId).orElseThrow(() ->
                new ResourceNotFoundException("Category", "categoryId", categoryId));
        category.setCategoryId(savedCategory.getCategoryId());
        return categoryRepository.save(category);
    }
}
