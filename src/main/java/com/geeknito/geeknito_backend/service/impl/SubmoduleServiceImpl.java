package com.geeknito.geeknito_backend.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;

import com.geeknito.geeknito_backend.dto.request.SubmoduleRequestDto;
import com.geeknito.geeknito_backend.dto.response.SubmoduleResponseDto;
import com.geeknito.geeknito_backend.entity.learning.ModuleEntity;
import com.geeknito.geeknito_backend.entity.learning.SubmoduleEntity;
import com.geeknito.geeknito_backend.exception.ResourceNotFoundException;
import com.geeknito.geeknito_backend.repository.ModuleRepository;
import com.geeknito.geeknito_backend.repository.SubmoduleRepository;
import com.geeknito.geeknito_backend.service.SubmoduleService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class SubmoduleServiceImpl implements SubmoduleService {

    private final SubmoduleRepository submoduleRepository;
    private final ModuleRepository moduleRepository;

    @Override
    public SubmoduleResponseDto createSubmodule(SubmoduleRequestDto request) {
        ModuleEntity module = moduleRepository.findById(request.getModuleId())
                .orElseThrow(() -> new ResourceNotFoundException("Module not found with id: " + request.getModuleId()));

        SubmoduleEntity submodule = SubmoduleEntity.builder()
                .title(request.getTitle())
                .description(request.getDescription())
                .metaTitle(request.getMetaTitle())
                .metaDescription(request.getMetaDescription())
                .canonicalUrl(request.getCanonicalUrl())
                .ogTitle(request.getOgTitle())
                .ogDescription(request.getOgDescription())
                .ogImage(request.getOgImage())
                .submoduleOrder(request.getSubmoduleOrder() != null ? request.getSubmoduleOrder() : 0)
                .isActive(request.getIsActive() != null ? request.getIsActive() : true)
                .slug(request.getSlug())
                .module(module)
                .build();

        SubmoduleEntity savedSubmodule = submoduleRepository.save(submodule);
        return mapToResponse(savedSubmodule);
    }

    @Override
    public List<SubmoduleResponseDto> getAllSubmodules() {
        return submoduleRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    @Override
    public SubmoduleResponseDto getSubmoduleById(Long id) {
        SubmoduleEntity submodule = submoduleRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Submodule not found with id: " + id));
        return mapToResponse(submodule);
    }

    @Override
    public List<SubmoduleResponseDto> getSubmodulesByModuleId(Long moduleId) {
        return submoduleRepository.findByModuleIdOrderBySubmoduleOrderAsc(moduleId)
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    @Override
    public SubmoduleResponseDto updateSubmodule(Long id, SubmoduleRequestDto request) {
        SubmoduleEntity submodule = submoduleRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Submodule not found with id: " + id));

        ModuleEntity module = moduleRepository.findById(request.getModuleId())
                .orElseThrow(() -> new ResourceNotFoundException("Module not found with id: " + request.getModuleId()));

        submodule.setTitle(request.getTitle());
        submodule.setDescription(request.getDescription());
        submodule.setMetaTitle(request.getMetaTitle());
        submodule.setMetaDescription(request.getMetaDescription());
        submodule.setCanonicalUrl(request.getCanonicalUrl());
        submodule.setOgTitle(request.getOgTitle());
        submodule.setOgDescription(request.getOgDescription());
        submodule.setOgImage(request.getOgImage());
        submodule.setSlug(request.getSlug());
        submodule.setModule(module);

        if (request.getSubmoduleOrder() != null) {
            submodule.setSubmoduleOrder(request.getSubmoduleOrder());
        }

        if (request.getIsActive() != null) {
            submodule.setIsActive(request.getIsActive());
        }

        SubmoduleEntity updatedSubmodule = submoduleRepository.save(submodule);
        return mapToResponse(updatedSubmodule);
    }

    @Override
    public void deleteSubmodule(Long id) {
        SubmoduleEntity submodule = submoduleRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Submodule not found with id: " + id));

        submoduleRepository.delete(submodule);
    }

    private SubmoduleResponseDto mapToResponse(SubmoduleEntity submodule) {
        return SubmoduleResponseDto.builder()
                .id(submodule.getId())
                .title(submodule.getTitle())
                .description(submodule.getDescription())
                .metaTitle(submodule.getMetaTitle())
                .metaDescription(submodule.getMetaDescription())
                .canonicalUrl(submodule.getCanonicalUrl())
                .ogTitle(submodule.getOgTitle())
                .ogDescription(submodule.getOgDescription())
                .ogImage(submodule.getOgImage())
                .submoduleOrder(submodule.getSubmoduleOrder())
                .isActive(submodule.getIsActive())
                .slug(submodule.getSlug())
                .moduleId(submodule.getModule().getId())
                .moduleTitle(submodule.getModule().getTitle())
                .createdAt(submodule.getCreatedAt())
                .updatedAt(submodule.getUpdatedAt())
                .build();
    }
}