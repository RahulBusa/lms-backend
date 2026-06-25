package com.geeknito.geeknito_backend.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.geeknito.geeknito_backend.entity.learning.SubmoduleEntity;

public interface SubmoduleRepository extends JpaRepository<SubmoduleEntity, Long> {
    List<SubmoduleEntity> findByModuleIdOrderBySubmoduleOrderAsc(Long moduleId);
    Optional<SubmoduleEntity> findBySlug(String slug);
}