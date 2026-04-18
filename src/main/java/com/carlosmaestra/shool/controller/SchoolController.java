package com.carlosmaestra.shool.controller;

import com.carlosmaestra.shool.dto.SchoolRequestDto;
import com.carlosmaestra.shool.dto.SchoolResponseDto;
import com.carlosmaestra.shool.service.SchoolService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.data.domain.Pageable;


@RestController
@RequestMapping("/schools")
public class SchoolController {

    private final SchoolService schoolService;

    public SchoolController(SchoolService schoolService) {
        this.schoolService = schoolService;
    }

    @PostMapping
    public ResponseEntity<SchoolResponseDto> create(@RequestBody @Valid SchoolRequestDto dto) {
        SchoolResponseDto created = schoolService.create(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @PutMapping("/{id}")
    public ResponseEntity<SchoolResponseDto> update(
            @PathVariable Long id,
            @RequestBody @Valid SchoolRequestDto dto
    ) {
        return ResponseEntity.ok(schoolService.update(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        schoolService.delete(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping
    @Operation(parameters = {
            @Parameter(name = "sort", hidden = true)
    })
    public Page<SchoolResponseDto> search(
            @RequestParam(required = false, defaultValue = "") String name,
            Pageable pageable
    ) {
        return schoolService.search(name, pageable);
    }

    @GetMapping("/{id}")
    public ResponseEntity<SchoolResponseDto> getById(@PathVariable Long id) {
        return ResponseEntity.ok(schoolService.getById(id));
    }
}
