package com.carlosmaestra.shool.service.impl;

import com.carlosmaestra.shool.dto.StudentRequestDto;
import com.carlosmaestra.shool.dto.StudentResponseDto;
import com.carlosmaestra.shool.entity.School;
import com.carlosmaestra.shool.entity.Student;
import com.carlosmaestra.shool.repository.SchoolRepository;
import com.carlosmaestra.shool.repository.StudentRepository;
import com.carlosmaestra.shool.service.StudentService;
import exception.CapacityExceededException;
import exception.ResourceNotFoundException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import java.util.Map;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class StudentServiceImpl implements StudentService {

    private final StudentRepository studentRepository;
    private final SchoolRepository schoolRepository;
    private final Map<String, String> enlistmentStatus = new ConcurrentHashMap<>();


    public StudentServiceImpl(StudentRepository studentRepository, SchoolRepository schoolRepository) {
        this.studentRepository = studentRepository;
        this.schoolRepository = schoolRepository;
    }

    @Override
    public StudentResponseDto create(StudentRequestDto dto) {

        School school = schoolRepository.findById(dto.schoolId())
                .orElseThrow(() -> new ResourceNotFoundException("School not found"));

        if (school.getStudents().size() >= school.getMaxCapacity()) {
            throw new CapacityExceededException("School is full");
        }

        Student student = new Student();
        student.setName(dto.name());
        student.setSchool(school);

        Student saved = studentRepository.save(student);

        return toResponse(saved);
    }

    @Override
    public StudentResponseDto update(Long id, StudentRequestDto dto) {

        Student student = studentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Student not found"));

        School school = schoolRepository.findById(dto.schoolId())
                .orElseThrow(() -> new ResourceNotFoundException("School not found"));

        student.setName(dto.name());
        student.setSchool(school);

        Student updated = studentRepository.save(student);

        return toResponse(updated);
    }

    @Override
    public void delete(Long id) {
        Student student = studentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Student not found"));

        studentRepository.delete(student);
    }

    @Override
    public StudentResponseDto getById(Long id) {
        Student student = studentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Student not found"));

        return toResponse(student);
    }

    @Override
    public Page<StudentResponseDto> search(Long schoolId, String name, Pageable pageable) {
        return studentRepository
                .searchStudents(schoolId, name, pageable)
                .map(this::toResponse);
    }

    private StudentResponseDto toResponse(Student student) {
        return new StudentResponseDto(
                student.getId(),
                student.getName(),
                student.getSchool().getId(),
                student.getSchool().getName()
        );
    }

    @Async
    public CompletableFuture<Void> enlistAsync(String operationId, Long studentId, Long schoolId) {
        enlistmentStatus.put(operationId, "RUNNING");

        return CompletableFuture.runAsync(() -> {
            try {
                Thread.sleep((long) (10000 + Math.random() * 3000));

                System.out.println("Enlisting COMPLETED...");

                enlistmentStatus.put(operationId, "COMPLETED");

            } catch (Exception e) {
                enlistmentStatus.put(operationId, "FAILED");
            }
        });
    }

    public String getEnlistmentStatus(String operationId) {
        return enlistmentStatus.getOrDefault(operationId, "PENDING");
    }

}
