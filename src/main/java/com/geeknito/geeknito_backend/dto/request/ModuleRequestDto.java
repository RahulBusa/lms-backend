package com.geeknito.geeknito_backend.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class ModuleRequestDto {

    @NotBlank(message = "Module title is required")
    private String title;

    private String description;

    private Integer moduleOrder;
    private Boolean isActive;

    @NotNull(message = "Course ID is required")
    private Long courseId;
}