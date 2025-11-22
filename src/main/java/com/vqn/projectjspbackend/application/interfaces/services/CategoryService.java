package com.vqn.projectjspbackend.application.interfaces.services;

import com.vqn.projectjspbackend.application.dtos.request.CategoryRequest;
import com.vqn.projectjspbackend.domain.entities.Category;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;

import java.util.List;
import java.util.Optional;

@Service
public interface CategoryService {

    List<Category> getAll();

    Optional<Category> findById(String id);

    Optional<Category> findByName(String name);

    Optional<Category> save(CategoryRequest categoryRequest);

    Optional<Category> update(String id, CategoryRequest categoryRequest);

}
