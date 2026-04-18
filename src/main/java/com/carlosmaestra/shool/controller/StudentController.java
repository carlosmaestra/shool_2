package com.carlosmaestra.shool.controller;

import com.carlosmaestra.shool.dto.StudentRequestDto;
import com.carlosmaestra.shool.dto.StudentResponseDto;
import com.carlosmaestra.shool.service.StudentService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;
import java.util.UUID;

@RestController
@RequestMapping("/students")
public class StudentController {

    private final StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    @PostMapping
    public StudentResponseDto create(@RequestBody StudentRequestDto dto) {
        return studentService.create(dto);
    }

    @PutMapping("/{id}")
    public StudentResponseDto update(@PathVariable Long id, @RequestBody StudentRequestDto dto) {
        return studentService.update(id, dto);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        studentService.delete(id);
    }

    @GetMapping("/{id}")
    public StudentResponseDto getById(@PathVariable Long id) {
        return studentService.getById(id);
    }

    @GetMapping
    @Operation(parameters = {
            @Parameter(name = "sort", hidden = true)
    })
    public Page<StudentResponseDto> search(
            @RequestParam Long schoolId,
            @RequestParam(defaultValue = "") String name,
            Pageable pageable
    ) {
        return studentService.search(schoolId, name, pageable);
    }

    @PostMapping("/enlist")
    public ResponseEntity<Map<String, String>> enlist(
            @RequestParam Long studentId,
            @RequestParam Long schoolId
    ) {
        String operationId = UUID.randomUUID().toString();

        studentService.enlistAsync(operationId, studentId, schoolId);

        return ResponseEntity.accepted().body(
                Map.of("operationId", operationId)
        );
    }

    @GetMapping("/enlist/{operationId}")
    public ResponseEntity<Map<String, String>> getEnlistStatus(
            @PathVariable String operationId
    ) {
        String status = studentService.getEnlistmentStatus(operationId);

        return ResponseEntity.ok(
                Map.of(
                        "operationId", operationId,
                        "status", status
                )
        );
    }


}
