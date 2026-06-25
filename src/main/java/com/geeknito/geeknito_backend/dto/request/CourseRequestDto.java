package com.geeknito.geeknito_backend.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class CourseRequestDto {

    @NotBlank(message = "Course title is required")
    private String title;

    @NotBlank(message = "Course slug is required")
    private String slug;

    private String description;
    private String shortDescription;
    private String level;
    private String language;
    private String duration;
    private String icon;
    private String thumbnail;
    private String bannerImage;

    private Boolean isActive;
    private Boolean isFeatured;

    @NotNull(message = "Category ID is required")
    private Long categoryId;
}