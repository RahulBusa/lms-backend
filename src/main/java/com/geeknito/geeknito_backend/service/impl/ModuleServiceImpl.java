package com.geeknito.geeknito_backend.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;

import com.geeknito.geeknito_backend.dto.request.ModuleRequestDto;
import com.geeknito.geeknito_backend.dto.response.ModuleResponseDto;
import com.geeknito.geeknito_backend.entity.learning.CourseEntity;
import com.geeknito.geeknito_backend.entity.learning.ModuleEntity;
import com.geeknito.geeknito_backend.exception.ResourceNotFoundException;
import com.geeknito.geeknito_backend.repository.CourseRepository;
import com.geeknito.geeknito_backend.repository.ModuleRepository;
import com.geeknito.geeknito_backend.service.ModuleService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ModuleServiceImpl implements ModuleService {

    private final ModuleRepository moduleRepository;
    private final CourseRepository courseRepository;

    @Override
    public ModuleResponseDto createModule(ModuleRequestDto request) {
        CourseEntity course = courseRepository.findById(request.getCourseId())
                .orElseThrow(() -> new ResourceNotFoundException("Course not found with id: " + request.getCourseId()));

        ModuleEntity module = ModuleEntity.builder()
                .title(request.getTitle())
                .description(request.getDescription())
                .moduleOrder(request.getModuleOrder() != null ? request.getModuleOrder() : 0)
                .isActive(request.getIsActive() != null ? request.getIsActive() : true)
                .course(course)
                .build();

        ModuleEntity savedModule = moduleRepository.save(module);
        return mapToResponse(savedModule);
    }

    @Override
    public List<ModuleResponseDto> getAllModules() {
        return moduleRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    @Override
    public ModuleResponseDto getModuleById(Long id) {
        ModuleEntity module = moduleRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Module not found with id: " + id));
        return mapToResponse(module);
    }

    @Override
    public List<ModuleResponseDto> getModulesByCourseId(Long courseId) {
        return moduleRepository.findByCourseIdOrderByModuleOrderAsc(courseId)
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    @Override
    public ModuleResponseDto updateModule(Long id, ModuleRequestDto request) {
        ModuleEntity module = moduleRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Module not found with id: " + id));

        CourseEntity course = courseRepository.findById(request.getCourseId())
                .orElseThrow(() -> new ResourceNotFoundException("Course not found with id: " + request.getCourseId()));

        module.setTitle(request.getTitle());
        module.setDescription(request.getDescription());
        module.setCourse(course);

        if (request.getModuleOrder() != null) {
            module.setModuleOrder(request.getModuleOrder());
        }

        if (request.getIsActive() != null) {
            module.setIsActive(request.getIsActive());
        }

        ModuleEntity updatedModule = moduleRepository.save(module);
        return mapToResponse(updatedModule);
    }

    @Override
    public void deleteModule(Long id) {
        ModuleEntity module = moduleRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Module not found with id: " + id));

        moduleRepository.delete(module);
    }

    private ModuleResponseDto mapToResponse(ModuleEntity module) {
        return ModuleResponseDto.builder()
                .id(module.getId())
                .title(module.getTitle())
                .description(module.getDescription())
                .moduleOrder(module.getModuleOrder())
                .isActive(module.getIsActive())
                .courseId(module.getCourse().getId())
                .courseTitle(module.getCourse().getTitle())
                .createdAt(module.getCreatedAt())
                .updatedAt(module.getUpdatedAt())
                .build();
    }
}