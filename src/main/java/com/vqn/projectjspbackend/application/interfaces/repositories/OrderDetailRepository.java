package com.vqn.projectjspbackend.application.interfaces.repositories;

import com.vqn.projectjspbackend.domain.entities.OrderDetail;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface OrderDetailRepository extends JpaRepository<OrderDetail, UUID> {
}
