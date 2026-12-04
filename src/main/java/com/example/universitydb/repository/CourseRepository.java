package com.example.universitydb.repository;

import com.example.universitydb.model.Course;
import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CourseRepository extends JpaRepository<Course, Long> {

    Optional<Course> findByCode(String code);

    List<Course> findByCreditsGreaterThanEqual(int minCredits);

    List<Course> findByLecturerDepartmentName(String departmentName);
}
