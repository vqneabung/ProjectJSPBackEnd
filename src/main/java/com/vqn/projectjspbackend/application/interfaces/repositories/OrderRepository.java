package com.vqn.projectjspbackend.application.interfaces.repositories;

import com.vqn.projectjspbackend.domain.entities.Order;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface OrderRepository extends JpaRepository<Order, UUID> {
}
