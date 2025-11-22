package com.vqn.projectjspbackend.application.interfaces.repositories;

import com.vqn.projectjspbackend.domain.entities.Category;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoryRepository extends JpaRepository<Category, String> {
}
