package com.geeknito.geeknito_backend.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;

import com.geeknito.geeknito_backend.dto.request.ContentRequestDto;
import com.geeknito.geeknito_backend.dto.response.ContentResponseDto;
import com.geeknito.geeknito_backend.entity.learning.ContentEntity;
import com.geeknito.geeknito_backend.entity.learning.SubmoduleEntity;
import com.geeknito.geeknito_backend.exception.ResourceNotFoundException;
import com.geeknito.geeknito_backend.repository.ContentRepository;
import com.geeknito.geeknito_backend.repository.SubmoduleRepository;
import com.geeknito.geeknito_backend.service.ContentService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ContentServiceImpl implements ContentService {

    private final ContentRepository contentRepository;
    private final SubmoduleRepository submoduleRepository;

    @Override
    public ContentResponseDto createContent(ContentRequestDto request) {
        SubmoduleEntity submodule = submoduleRepository.findById(request.getSubmoduleId())
                .orElseThrow(() -> new ResourceNotFoundException("Submodule not found with id: " + request.getSubmoduleId()));

        ContentEntity content = ContentEntity.builder()
                .type(request.getType())
                .text(request.getText())
                .code(request.getCode())
                .language(request.getLanguage())
                .videoUrl(request.getVideoUrl())
                .imageUrl(request.getImageUrl())
                .alt(request.getAlt())
                .caption(request.getCaption())
                .title(request.getTitle())
                .headingLevel(request.getHeadingLevel())
                .contentOrder(request.getContentOrder() != null ? request.getContentOrder() : 0)
                .isActive(request.getIsActive() != null ? request.getIsActive() : true)
                .submodule(submodule)
                .build();

        ContentEntity savedContent = contentRepository.save(content);
        return mapToResponse(savedContent);
    }

    @Override
    public List<ContentResponseDto> getAllContents() {
        return contentRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    @Override
    public ContentResponseDto getContentById(Long id) {
        ContentEntity content = contentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Content not found with id: " + id));
        return mapToResponse(content);
    }

    @Override
    public List<ContentResponseDto> getContentsBySubmoduleId(Long submoduleId) {
        return contentRepository.findBySubmoduleIdOrderByContentOrderAsc(submoduleId)
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    @Override
    public ContentResponseDto updateContent(Long id, ContentRequestDto request) {
        ContentEntity content = contentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Content not found with id: " + id));

        SubmoduleEntity submodule = submoduleRepository.findById(request.getSubmoduleId())
                .orElseThrow(() -> new ResourceNotFoundException("Submodule not found with id: " + request.getSubmoduleId()));

        content.setType(request.getType());
        content.setText(request.getText());
        content.setCode(request.getCode());
        content.setLanguage(request.getLanguage());
        content.setVideoUrl(request.getVideoUrl());
        content.setImageUrl(request.getImageUrl());
        content.setAlt(request.getAlt());
        content.setCaption(request.getCaption());
        content.setTitle(request.getTitle());
        content.setHeadingLevel(request.getHeadingLevel());
        content.setSubmodule(submodule);

        if (request.getContentOrder() != null) {
            content.setContentOrder(request.getContentOrder());
        }

        if (request.getIsActive() != null) {
            content.setIsActive(request.getIsActive());
        }

        ContentEntity updatedContent = contentRepository.save(content);
        return mapToResponse(updatedContent);
    }

    @Override
    public void deleteContent(Long id) {
        ContentEntity content = contentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Content not found with id: " + id));

        contentRepository.delete(content);
    }

    private ContentResponseDto mapToResponse(ContentEntity content) {
        return ContentResponseDto.builder()
                .id(content.getId())
                .type(content.getType())
                .text(content.getText())
                .code(content.getCode())
                .language(content.getLanguage())
                .videoUrl(content.getVideoUrl())
                .imageUrl(content.getImageUrl())
                .alt(content.getAlt())
                .caption(content.getCaption())
                .title(content.getTitle())
                .headingLevel(content.getHeadingLevel())
                .contentOrder(content.getContentOrder())
                .isActive(content.getIsActive())
                .submoduleId(content.getSubmodule().getId())
                .submoduleTitle(content.getSubmodule().getTitle())
                .createdAt(content.getCreatedAt())
                .updatedAt(content.getUpdatedAt())
                .build();
    }
}