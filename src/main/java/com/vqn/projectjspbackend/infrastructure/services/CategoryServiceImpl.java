package com.vqn.projectjspbackend.infrastructure.services;

import com.vqn.projectjspbackend.application.dtos.request.CategoryRequest;
import com.vqn.projectjspbackend.application.interfaces.repositories.CategoryRepository;
import com.vqn.projectjspbackend.application.interfaces.services.CategoryService;
import com.vqn.projectjspbackend.domain.entities.Category;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class CategoryServiceImpl implements CategoryService {

    private final CategoryRepository categoryRepository;
    private final ModelMapper modelMapper;

    public CategoryServiceImpl(CategoryRepository categoryRepository, ModelMapper modelMapper) {
        this.categoryRepository = categoryRepository;
        this.modelMapper = modelMapper;
    }


    @Override
    public List<Category> getAll() {
        return categoryRepository.findAll();
    }

    @Override
    public Optional<Category> findById(String id) {
        return categoryRepository.findById(UUID.fromString(id));
    }

    @Override
    public Optional<Category> findByName(String name) {
        return categoryRepository.findAll()
                .stream()
                .filter(c -> c.getCategoryName().equalsIgnoreCase(name))
                .findFirst();
    }

    @Override
    public Optional<Category> save(CategoryRequest categoryRequest) {
        Category category = modelMapper.map(categoryRequest, Category.class);
        Category savedCategory = categoryRepository.save(category);
        return Optional.of(savedCategory);
    }

    @Override
    public Optional<Category> update(String id, CategoryRequest categoryRequest) {
        Optional<Category> existingCategoryOpt = categoryRepository.findById(UUID.fromString(id));
        if (existingCategoryOpt.isPresent()) {  
            Category existingCategory = existingCategoryOpt.get();
            modelMapper.map(categoryRequest, existingCategory);
            Category updatedCategory = categoryRepository.save(existingCategory);
            return Optional.of(updatedCategory);
        }
        return Optional.empty();
    }
}
