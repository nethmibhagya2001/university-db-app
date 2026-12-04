package com.example.universitydb.repository;

import com.example.universitydb.model.Enrollment;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface EnrollmentRepository extends JpaRepository<Enrollment, Long> {

    List<Enrollment> findByStudentStudentCode(String studentCode);

    List<Enrollment> findByCourseCode(String courseCode);

    List<Enrollment> findByGrade(String grade);

    @Query("SELECT e.course.code AS courseCode, e.course.title AS title, COUNT(e) AS enrolledCount "
            + "FROM Enrollment e GROUP BY e.course.code, e.course.title ORDER BY e.course.code")
    List<CourseEnrollmentCount> countEnrollmentsPerCourse();

    interface CourseEnrollmentCount {

        String getCourseCode();

        String getTitle();

        Long getEnrolledCount();
    }
}
