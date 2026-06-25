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

import com.geeknito.geeknito_backend.dto.request.SubmoduleRequestDto;
import com.geeknito.geeknito_backend.dto.response.SubmoduleResponseDto;
import com.geeknito.geeknito_backend.service.SubmoduleService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/submodules")
@RequiredArgsConstructor
public class SubmoduleController {

    private final SubmoduleService submoduleService;

    @PostMapping
    public ResponseEntity<SubmoduleResponseDto> createSubmodule(@Valid @RequestBody SubmoduleRequestDto request) {
        SubmoduleResponseDto response = submoduleService.createSubmodule(request);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<SubmoduleResponseDto>> getAllSubmodules() {
        return ResponseEntity.ok(submoduleService.getAllSubmodules());
    }

    @GetMapping("/{id}")
    public ResponseEntity<SubmoduleResponseDto> getSubmoduleById(@PathVariable Long id) {
        return ResponseEntity.ok(submoduleService.getSubmoduleById(id));
    }

    @GetMapping("/module/{moduleId}")
    public ResponseEntity<List<SubmoduleResponseDto>> getSubmodulesByModuleId(@PathVariable Long moduleId) {
        return ResponseEntity.ok(submoduleService.getSubmodulesByModuleId(moduleId));
    }

    @PutMapping("/{id}")
    public ResponseEntity<SubmoduleResponseDto> updateSubmodule(
            @PathVariable Long id,
            @Valid @RequestBody SubmoduleRequestDto request) {
        return ResponseEntity.ok(submoduleService.updateSubmodule(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteSubmodule(@PathVariable Long id) {
        submoduleService.deleteSubmodule(id);
        return ResponseEntity.ok("Submodule deleted successfully");
    }
}