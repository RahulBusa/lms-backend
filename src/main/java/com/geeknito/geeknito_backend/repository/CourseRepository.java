package com.geeknito.geeknito_backend.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.geeknito.geeknito_backend.entity.learning.CourseEntity;

public interface CourseRepository extends JpaRepository<CourseEntity, Long> {
    Optional<CourseEntity> findBySlug(String slug);
    List<CourseEntity> findByCategoryId(Long categoryId);
}