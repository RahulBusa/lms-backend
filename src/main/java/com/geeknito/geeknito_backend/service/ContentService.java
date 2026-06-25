package com.geeknito.geeknito_backend.service;

import java.util.List;

import com.geeknito.geeknito_backend.dto.request.ContentRequestDto;
import com.geeknito.geeknito_backend.dto.response.ContentResponseDto;

public interface ContentService {
    ContentResponseDto createContent(ContentRequestDto request);
    List<ContentResponseDto> getAllContents();
    ContentResponseDto getContentById(Long id);
    List<ContentResponseDto> getContentsBySubmoduleId(Long submoduleId);
    ContentResponseDto updateContent(Long id, ContentRequestDto request);
    void deleteContent(Long id);
}