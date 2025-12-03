package com.vqn.projectjspbackend.api.controllers;

import com.vqn.projectjspbackend.application.dtos.request.CategoryRequest;
import com.vqn.projectjspbackend.application.dtos.response.BaseResponse;
import com.vqn.projectjspbackend.application.interfaces.repositories.CategoryRepository;
import com.vqn.projectjspbackend.application.interfaces.services.CategoryService;
import com.vqn.projectjspbackend.domain.entities.Category;
import com.vqn.projectjspbackend.infrastructure.services.CategoryServiceImpl;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/category")
public class CategoriesController {

    private final CategoryService categoryService;

    public CategoriesController(CategoryService categoryService) {
        this.categoryService = categoryService;
    }

    @GetMapping("/{id}" )
    public BaseResponse<Category> getCategoryById(@PathVariable String id) {
        var category = categoryService.findById(id);
        return category
                .map(value -> new BaseResponse<>(true, "Category found", value))
                .orElseGet(() -> new BaseResponse<>(false, "Category not found", null));
    }

    @GetMapping
    public BaseResponse<Iterable<Category>> getAllCategories() {
        var categories = categoryService.getAll();
        return new BaseResponse<>(true, "Categories retrieved", categories);
    }

    @PostMapping
    public BaseResponse<Category> createCategory(@RequestBody CategoryRequest request) {
        try {
            var category = categoryService.save(request);
            return category
                    .map(value -> new BaseResponse<>(true, "Category created", value))
                    .orElseGet(() -> new BaseResponse<>(false, "Category could not be created", null));
        } catch (Exception e) {
            return new BaseResponse<>(false, "Error creating category: " + e.getMessage(), null);
        }
    }

    @PutMapping("/{id}")
    public BaseResponse<Category> updateCategory(@PathVariable String id, @RequestBody CategoryRequest request) {
        try {
            var category = categoryService.update(id, request);
            return category
                    .map(value -> new BaseResponse<>(true, "Category updated", value))
                    .orElseGet(() -> new BaseResponse<>(false, "Category could not be updated", null));
        } catch (Exception e) {
            return new BaseResponse<>(false, "Error updating category: " + e.getMessage(), null);
        }
    }

}
