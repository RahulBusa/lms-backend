package com.geeknito.geeknito_backend.dto.response;

import java.time.LocalDateTime;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class ModuleResponseDto {
    private Long id;
    private String title;
    private String description;
    private Integer moduleOrder;
    private Boolean isActive;

    private Long courseId;
    private String courseTitle;

    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}