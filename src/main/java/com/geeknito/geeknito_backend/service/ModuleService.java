package com.geeknito.geeknito_backend.service;

import java.util.List;

import com.geeknito.geeknito_backend.dto.request.ModuleRequestDto;
import com.geeknito.geeknito_backend.dto.response.ModuleResponseDto;

public interface ModuleService {
    ModuleResponseDto createModule(ModuleRequestDto request);
    List<ModuleResponseDto> getAllModules();
    ModuleResponseDto getModuleById(Long id);
    List<ModuleResponseDto> getModulesByCourseId(Long courseId);
    ModuleResponseDto updateModule(Long id, ModuleRequestDto request);
    void deleteModule(Long id);
}