package com.geeknito.geeknito_backend.dto.response;

import java.time.LocalDateTime;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class ContentResponseDto {
    private Long id;
    private String type;
    private String text;
    private String code;
    private String language;
    private String videoUrl;
    private String imageUrl;
    private String alt;
    private String caption;
    private String title;
    private Integer headingLevel;
    private Integer contentOrder;
    private Boolean isActive;

    private Long submoduleId;
    private String submoduleTitle;

    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}