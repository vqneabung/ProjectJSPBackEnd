package com.vqn.projectjspbackend.application.interfaces.services;

import com.vqn.projectjspbackend.application.dtos.request.CategoryRequest;
import com.vqn.projectjspbackend.domain.entities.Category;

import java.util.List;
import java.util.Optional;

public interface BaseService<TRequest, TEntity> {

    List<TEntity> getAll();

    Optional<TEntity> findById(String id);

    Optional<TEntity> save(TRequest request);

    Optional<TEntity> update(String id, TRequest request);

}
