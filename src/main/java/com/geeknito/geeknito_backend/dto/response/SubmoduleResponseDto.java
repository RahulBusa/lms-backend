package com.geeknito.geeknito_backend.dto.response;

import java.time.LocalDateTime;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class SubmoduleResponseDto {
    private Long id;
    private String title;
    private String description;
    private String metaTitle;
    private String metaDescription;
    private String canonicalUrl;
    private String ogTitle;
    private String ogDescription;
    private String ogImage;
    private Integer submoduleOrder;
    private Boolean isActive;
    private String slug;

    private Long moduleId;
    private String moduleTitle;

    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}