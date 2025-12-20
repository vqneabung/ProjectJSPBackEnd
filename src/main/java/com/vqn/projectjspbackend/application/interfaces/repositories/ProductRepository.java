package com.vqn.projectjspbackend.application.interfaces.repositories;

import com.vqn.projectjspbackend.domain.entities.Product;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface ProductRepository extends JpaRepository<Product, UUID> {
}
