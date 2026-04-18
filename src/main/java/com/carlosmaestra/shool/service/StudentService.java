package com.carlosmaestra.shool.service;

import com.carlosmaestra.shool.dto.StudentRequestDto;
import com.carlosmaestra.shool.dto.StudentResponseDto;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.concurrent.CompletableFuture;

public interface StudentService {

    StudentResponseDto create(StudentRequestDto dto);

    StudentResponseDto update(Long id, StudentRequestDto dto);

    void delete(Long id);

    StudentResponseDto getById(Long id);

    Page<StudentResponseDto> search(Long schoolId, String name, Pageable pageable);

    public String getEnlistmentStatus(String operationId);

    public CompletableFuture<Void> enlistAsync(String operationId, Long studentId, Long schoolId);

}