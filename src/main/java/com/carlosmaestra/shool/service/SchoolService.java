package com.carlosmaestra.shool.service;

import com.carlosmaestra.shool.dto.SchoolRequestDto;
import com.carlosmaestra.shool.dto.SchoolResponseDto;
import org.springframework.data.domain.Page;

import org.springframework.data.domain.Pageable;

public interface SchoolService {
    SchoolResponseDto create(SchoolRequestDto dto);
    SchoolResponseDto update(Long id, SchoolRequestDto dto);
    void delete(Long id);
    Page<SchoolResponseDto> search(String name, Pageable pageable);
    SchoolResponseDto getById(Long id);
}
