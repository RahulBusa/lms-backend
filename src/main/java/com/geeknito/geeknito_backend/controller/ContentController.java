package com.geeknito.geeknito_backend.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.geeknito.geeknito_backend.dto.request.ContentRequestDto;
import com.geeknito.geeknito_backend.dto.response.ContentResponseDto;
import com.geeknito.geeknito_backend.service.ContentService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/contents")
@RequiredArgsConstructor
public class ContentController {

    private final ContentService contentService;

    @PostMapping
    public ResponseEntity<ContentResponseDto> createContent(@Valid @RequestBody ContentRequestDto request) {
        ContentResponseDto response = contentService.createContent(request);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<ContentResponseDto>> getAllContents() {
        return ResponseEntity.ok(contentService.getAllContents());
    }

    @GetMapping("/{id}")
    public ResponseEntity<ContentResponseDto> getContentById(@PathVariable Long id) {
        return ResponseEntity.ok(contentService.getContentById(id));
    }

    @GetMapping("/submodule/{submoduleId}")
    public ResponseEntity<List<ContentResponseDto>> getContentsBySubmoduleId(@PathVariable Long submoduleId) {
        return ResponseEntity.ok(contentService.getContentsBySubmoduleId(submoduleId));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ContentResponseDto> updateContent(
            @PathVariable Long id,
            @Valid @RequestBody ContentRequestDto request) {
        return ResponseEntity.ok(contentService.updateContent(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteContent(@PathVariable Long id) {
        contentService.deleteContent(id);
        return ResponseEntity.ok("Content deleted successfully");
    }
}