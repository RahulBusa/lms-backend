package com.geeknito.geeknito_backend.service;

import java.util.List;

import com.geeknito.geeknito_backend.dto.request.CourseRequestDto;
import com.geeknito.geeknito_backend.dto.response.CourseResponseDto;

public interface CourseService {
    CourseResponseDto createCourse(CourseRequestDto request);
    List<CourseResponseDto> getAllCourses();
    CourseResponseDto getCourseById(Long id);
    List<CourseResponseDto> getCoursesByCategoryId(Long categoryId);
    CourseResponseDto updateCourse(Long id, CourseRequestDto request);
    void deleteCourse(Long id);
}