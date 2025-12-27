package com.examly.springapp.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import com.examly.springapp.model.Category;
import com.examly.springapp.repository.CategoryRepo;

@Service
public class CategoryServiceImpl implements CategoryService {
 @Autowired
    private CategoryRepo categoryRepo;

    @Override
    public Category addCategory(Category category) {
        return categoryRepo.save(category);
    }

    @Override
    public List<Category> getAllCategories() {
        return categoryRepo.findAll();
    }

    @Override
    public Category getCategoryById(int id) {
        return categoryRepo.findById(id).orElse(null);
    }

    @Override
    public Category updateCategory(int id, Category category) {
        Optional<Category> existingOpt = categoryRepo.findById(id);
        if (existingOpt.isEmpty()) {
            return null;
        }
        Category existing = existingOpt.get();
        existing.setCategoryName(category.getCategoryName());
        return categoryRepo.save(existing);
    }

    @Override
    public boolean deleteCategory(int id) {
        if (categoryRepo.existsById(id)) {
            categoryRepo.deleteById(id);
            return true;
        }
        return false;
    }

    @Override
    public Page<Category> getCategoriesWithPagination(int page, int size, String sortBy) {
        return categoryRepo.findAll(PageRequest.of(page, size, Sort.by(sortBy)));
    }

    // Optional simpler pagination method without sortBy
    @Override
    public Page<Category> getCategoriesWithPagination(int page, int size) {
        return getCategoriesWithPagination(page, size, "categoryId");
    }
}
