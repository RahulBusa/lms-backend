package com.geeknito.geeknito_backend.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class ContentRequestDto {

    @NotBlank(message = "Content type is required")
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

    @NotNull(message = "Submodule ID is required")
    private Long submoduleId;
}