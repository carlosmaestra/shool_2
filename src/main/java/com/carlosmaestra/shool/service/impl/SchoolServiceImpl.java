package com.carlosmaestra.shool.service.impl;

import com.carlosmaestra.shool.dto.SchoolRequestDto;
import com.carlosmaestra.shool.dto.SchoolResponseDto;
import com.carlosmaestra.shool.entity.School;
import com.carlosmaestra.shool.repository.SchoolRepository;
import com.carlosmaestra.shool.service.SchoolService;
import exception.ConflictException;
import exception.ResourceNotFoundException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
public class SchoolServiceImpl implements SchoolService {

    private final SchoolRepository schoolRepository;

    public SchoolServiceImpl(SchoolRepository schoolRepository) {
        this.schoolRepository = schoolRepository;
    }

    @Override
    public SchoolResponseDto create(SchoolRequestDto dto) {

        // Validar nombre duplicado
        if (schoolRepository.existsByNameIgnoreCase(dto.name())) {
            throw new ConflictException("A school with this name already exists");
        }

        School school = new School();
        school.setName(dto.name());
        school.setMaxCapacity(dto.maxCapacity());

        School saved = schoolRepository.save(school);

        return toResponse(saved);
    }

    @Override
    public SchoolResponseDto update(Long id, SchoolRequestDto dto) {

        School school = schoolRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("School not found"));

        // Validar duplicado si cambia el nombre
        if (!school.getName().equalsIgnoreCase(dto.name())
                && schoolRepository.existsByNameIgnoreCase(dto.name())) {
            throw new ConflictException("A school with this name already exists");
        }

        school.setName(dto.name());
        school.setMaxCapacity(dto.maxCapacity());

        School updated = schoolRepository.save(school);

        return toResponse(updated);
    }

    @Override
    public void delete(Long id) {
        School school = schoolRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("School not found"));

        schoolRepository.delete(school);
    }

    public Page<SchoolResponseDto> search(String name, Pageable pageable) {
        return schoolRepository
                .findByNameIgnoreCaseContaining(name, pageable)
                .map(this::toResponse);
    }

    @Override
    public SchoolResponseDto getById(Long id) {
        School school = schoolRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("School not found"));

        return toResponse(school);
    }

    private SchoolResponseDto toResponse(School school) {
        return new SchoolResponseDto(
                school.getId(),
                school.getName(),
                school.getMaxCapacity()
        );
    }
}
