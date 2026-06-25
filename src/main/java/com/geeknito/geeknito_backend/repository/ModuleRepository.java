package com.geeknito.geeknito_backend.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.geeknito.geeknito_backend.entity.learning.ModuleEntity;

public interface ModuleRepository extends JpaRepository<ModuleEntity, Long> {
    List<ModuleEntity> findByCourseIdOrderByModuleOrderAsc(Long courseId);
}