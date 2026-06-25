package com.geeknito.geeknito_backend.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.geeknito.geeknito_backend.entity.learning.ContentEntity;

public interface ContentRepository extends JpaRepository<ContentEntity, Long> {
    List<ContentEntity> findBySubmoduleIdOrderByContentOrderAsc(Long submoduleId);
}