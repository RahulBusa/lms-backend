package com.geeknito.geeknito_backend.dto.response;

import java.time.LocalDateTime;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class CourseResponseDto {
    private Long id;
    private String title;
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

    private Long categoryId;
    private String categoryName;

    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}