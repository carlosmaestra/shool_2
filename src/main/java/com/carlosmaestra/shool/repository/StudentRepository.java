package com.carlosmaestra.shool.repository;

import com.carlosmaestra.shool.entity.Student;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface StudentRepository extends JpaRepository<Student, Long> {

    @Query(
            value = "SELECT * FROM students " +
                    "WHERE school_id = :schoolId " +
                    "AND LOWER(name) LIKE LOWER(CONCAT('%', :name, '%'))",
            countQuery = "SELECT COUNT(*) FROM students " +
                    "WHERE school_id = :schoolId " +
                    "AND LOWER(name) LIKE LOWER(CONCAT('%', :name, '%'))",
            nativeQuery = true
    )
    Page<Student> searchStudents(
            @Param("schoolId") Long schoolId,
            @Param("name") String name,
            Pageable pageable
    );
}
