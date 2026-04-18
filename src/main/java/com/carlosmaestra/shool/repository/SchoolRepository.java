package com.carlosmaestra.shool.repository;

import com.carlosmaestra.shool.entity.School;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SchoolRepository extends JpaRepository<School, Long> {

    boolean existsByNameIgnoreCase(String name);

    Page<School> findByNameIgnoreCaseContaining(String name, Pageable pageable);
}
