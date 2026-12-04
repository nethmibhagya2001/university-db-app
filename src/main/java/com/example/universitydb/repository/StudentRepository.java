package com.example.universitydb.repository;

import com.example.universitydb.model.Student;
import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepository extends JpaRepository<Student, Long> {

    Optional<Student> findByStudentCode(String studentCode);

    List<Student> findByFullNameContainingIgnoreCase(String name);

    boolean existsByEmail(String email);
}
