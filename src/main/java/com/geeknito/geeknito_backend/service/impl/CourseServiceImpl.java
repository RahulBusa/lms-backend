package com.geeknito.geeknito_backend.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;

import com.geeknito.geeknito_backend.dto.request.CourseRequestDto;
import com.geeknito.geeknito_backend.dto.response.CourseResponseDto;
import com.geeknito.geeknito_backend.entity.learning.CategoryEntity;
import com.geeknito.geeknito_backend.entity.learning.CourseEntity;
import com.geeknito.geeknito_backend.exception.ResourceNotFoundException;
import com.geeknito.geeknito_backend.repository.CategoryRepository;
import com.geeknito.geeknito_backend.repository.CourseRepository;
import com.geeknito.geeknito_backend.service.CourseService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class CourseServiceImpl implements CourseService {

    private final CourseRepository courseRepository;
    private final CategoryRepository categoryRepository;

    @Override
    public CourseResponseDto createCourse(CourseRequestDto request) {
        CategoryEntity category = categoryRepository.findById(request.getCategoryId())
                .orElseThrow(() -> new ResourceNotFoundException("Category not found with id: " + request.getCategoryId()));

        CourseEntity course = CourseEntity.builder()
                .title(request.getTitle())
                .slug(request.getSlug())
                .description(request.getDescription())
                .shortDescription(request.getShortDescription())
                .level(request.getLevel())
                .language(request.getLanguage())
                .duration(request.getDuration())
                .icon(request.getIcon())
                .thumbnail(request.getThumbnail())
                .bannerImage(request.getBannerImage())
                .isActive(request.getIsActive() != null ? request.getIsActive() : true)
                .isFeatured(request.getIsFeatured() != null ? request.getIsFeatured() : false)
                .category(category)
                .build();

        CourseEntity savedCourse = courseRepository.save(course);
        return mapToResponse(savedCourse);
    }

    @Override
    public List<CourseResponseDto> getAllCourses() {
        return courseRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    @Override
    public CourseResponseDto getCourseById(Long id) {
        CourseEntity course = courseRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Course not found with id: " + id));
        return mapToResponse(course);
    }

    @Override
    public List<CourseResponseDto> getCoursesByCategoryId(Long categoryId) {
        return courseRepository.findByCategoryId(categoryId)
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    @Override
    public CourseResponseDto updateCourse(Long id, CourseRequestDto request) {
        CourseEntity course = courseRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Course not found with id: " + id));

        CategoryEntity category = categoryRepository.findById(request.getCategoryId())
                .orElseThrow(() -> new ResourceNotFoundException("Category not found with id: " + request.getCategoryId()));

        course.setTitle(request.getTitle());
        course.setSlug(request.getSlug());
        course.setDescription(request.getDescription());
        course.setShortDescription(request.getShortDescription());
        course.setLevel(request.getLevel());
        course.setLanguage(request.getLanguage());
        course.setDuration(request.getDuration());
        course.setIcon(request.getIcon());
        course.setThumbnail(request.getThumbnail());
        course.setBannerImage(request.getBannerImage());
        course.setCategory(category);

        if (request.getIsActive() != null) {
            course.setIsActive(request.getIsActive());
        }

        if (request.getIsFeatured() != null) {
            course.setIsFeatured(request.getIsFeatured());
        }

        CourseEntity updatedCourse = courseRepository.save(course);
        return mapToResponse(updatedCourse);
    }

    @Override
    public void deleteCourse(Long id) {
        CourseEntity course = courseRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Course not found with id: " + id));

        courseRepository.delete(course);
    }

    private CourseResponseDto mapToResponse(CourseEntity course) {
        return CourseResponseDto.builder()
                .id(course.getId())
                .title(course.getTitle())
                .slug(course.getSlug())
                .description(course.getDescription())
                .shortDescription(course.getShortDescription())
                .level(course.getLevel())
                .language(course.getLanguage())
                .duration(course.getDuration())
                .icon(course.getIcon())
                .thumbnail(course.getThumbnail())
                .bannerImage(course.getBannerImage())
                .isActive(course.getIsActive())
                .isFeatured(course.getIsFeatured())
                .categoryId(course.getCategory().getId())
                .categoryName(course.getCategory().getName())
                .createdAt(course.getCreatedAt())
                .updatedAt(course.getUpdatedAt())
                .build();
    }
}