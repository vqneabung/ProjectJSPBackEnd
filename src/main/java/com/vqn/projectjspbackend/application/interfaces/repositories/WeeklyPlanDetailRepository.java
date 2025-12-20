package com.vqn.projectjspbackend.application.interfaces.repositories;

import com.vqn.projectjspbackend.domain.entities.WeeklyPlanDetail;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface WeeklyPlanDetailRepository extends JpaRepository<WeeklyPlanDetail, UUID> {
}
