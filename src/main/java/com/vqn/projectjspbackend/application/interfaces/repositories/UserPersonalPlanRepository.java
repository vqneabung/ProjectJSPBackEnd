package com.vqn.projectjspbackend.application.interfaces.repositories;

import com.vqn.projectjspbackend.domain.entities.UserPersonalPlan;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface UserPersonalPlanRepository extends JpaRepository<UserPersonalPlan, UUID> {
}
