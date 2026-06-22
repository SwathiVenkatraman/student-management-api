package com.swathi.studentmanagement.repository;

import com.swathi.studentmanagement.model.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface StudentRepository extends JpaRepository<Student, Long> {

    // Spring Data JPA auto-generates SQL for these just from the method name!

    Optional<Student> findByEmail(String email);

    boolean existsByEmail(String email);

}
