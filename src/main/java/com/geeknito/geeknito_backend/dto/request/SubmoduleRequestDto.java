package com.geeknito.geeknito_backend.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class SubmoduleRequestDto {

    @NotBlank(message = "Submodule title is required")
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

    @NotBlank(message = "Submodule slug is required")
    private String slug;

    @NotNull(message = "Module ID is required")
    private Long moduleId;
}