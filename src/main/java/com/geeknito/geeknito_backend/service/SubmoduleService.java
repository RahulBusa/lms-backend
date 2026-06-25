package com.geeknito.geeknito_backend.service;

import java.util.List;

import com.geeknito.geeknito_backend.dto.request.SubmoduleRequestDto;
import com.geeknito.geeknito_backend.dto.response.SubmoduleResponseDto;

public interface SubmoduleService {
    SubmoduleResponseDto createSubmodule(SubmoduleRequestDto request);
    List<SubmoduleResponseDto> getAllSubmodules();
    SubmoduleResponseDto getSubmoduleById(Long id);
    List<SubmoduleResponseDto> getSubmodulesByModuleId(Long moduleId);
    SubmoduleResponseDto updateSubmodule(Long id, SubmoduleRequestDto request);
    void deleteSubmodule(Long id);
}