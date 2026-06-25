package com.geeknito.geeknito_backend.dto.request;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class CategoryRequestDto {

    @NotBlank(message = "Category name is required")
    private String name;

    private String icon;
    private String description;
    private String color;
    private Boolean isActive;
}