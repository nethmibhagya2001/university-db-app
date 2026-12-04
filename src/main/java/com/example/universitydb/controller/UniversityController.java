package com.example.universitydb.controller;

import com.example.universitydb.dto.CourseCountDto;
import com.example.universitydb.dto.CourseDto;
import com.example.universitydb.dto.EnrollmentDto;
import com.example.universitydb.dto.LecturerDto;
import com.example.universitydb.dto.StudentDto;
import com.example.universitydb.model.Course;
import com.example.universitydb.model.Department;
import com.example.universitydb.model.Enrollment;
import com.example.universitydb.model.Lecturer;
import com.example.universitydb.model.Student;
import com.example.universitydb.repository.CourseRepository;
import com.example.universitydb.repository.DepartmentRepository;
import com.example.universitydb.repository.EnrollmentRepository;
import com.example.universitydb.repository.StudentRepository;
import java.util.List;
import org.springframework.http.ResponseEntity;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
@Transactional(readOnly = true)
public class UniversityController {

    private final StudentRepository studentRepository;
    private final CourseRepository courseRepository;
    private final DepartmentRepository departmentRepository;
    private final EnrollmentRepository enrollmentRepository;

    public UniversityController(
            StudentRepository studentRepository,
            CourseRepository courseRepository,
            DepartmentRepository departmentRepository,
            EnrollmentRepository enrollmentRepository) {
        this.studentRepository = studentRepository;
        this.courseRepository = courseRepository;
        this.departmentRepository = departmentRepository;
        this.enrollmentRepository = enrollmentRepository;
    }

    @GetMapping("/students")
    public List<StudentDto> getStudents(@RequestParam(required = false) String name) {
        List<Student> students = name == null
                ? studentRepository.findAll()
                : studentRepository.findByFullNameContainingIgnoreCase(name);
        return students.stream().map(UniversityController::toStudentDto).toList();
    }

    @GetMapping("/students/{code}")
    public ResponseEntity<StudentDto> getStudent(@PathVariable String code) {
        return studentRepository.findByStudentCode(code)
                .map(UniversityController::toStudentDto)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @GetMapping("/courses")
    public List<CourseDto> getCourses(
            @RequestParam(required = false) Integer minCredits,
            @RequestParam(required = false) String department) {
        List<Course> courses;
        if (minCredits != null && department != null) {
            courses = courseRepository.findByCreditsGreaterThanEqual(minCredits).stream()
                    .filter(course -> course.getLecturer().getDepartment().getName().equals(department))
                    .toList();
        } else if (minCredits != null) {
            courses = courseRepository.findByCreditsGreaterThanEqual(minCredits);
        } else if (department != null) {
            courses = courseRepository.findByLecturerDepartmentName(department);
        } else {
            courses = courseRepository.findAll();
        }
        return courses.stream().map(UniversityController::toCourseDto).toList();
    }

    @GetMapping("/departments/{code}/lecturers")
    public ResponseEntity<List<LecturerDto>> getDepartmentLecturers(@PathVariable String code) {
        return departmentRepository.findByCodeWithLecturers(code)
                .map(Department::getLecturers)
                .map(lecturers -> lecturers.stream().map(UniversityController::toLecturerDto).toList())
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @GetMapping("/enrollments")
    public List<EnrollmentDto> getEnrollments(
            @RequestParam(required = false) String studentCode,
            @RequestParam(required = false) String courseCode,
            @RequestParam(required = false) String grade) {
        List<Enrollment> enrollments;
        if (studentCode != null) {
            enrollments = enrollmentRepository.findByStudentStudentCode(studentCode);
            if (courseCode != null) {
                enrollments = enrollments.stream()
                        .filter(enrollment -> enrollment.getCourse().getCode().equals(courseCode))
                        .toList();
            }
            if (grade != null) {
                enrollments = enrollments.stream()
                        .filter(enrollment -> grade.equals(enrollment.getGrade()))
                        .toList();
            }
        } else if (courseCode != null) {
            enrollments = enrollmentRepository.findByCourseCode(courseCode);
            if (grade != null) {
                enrollments = enrollments.stream()
                        .filter(enrollment -> grade.equals(enrollment.getGrade()))
                        .toList();
            }
        } else if (grade != null) {
            enrollments = enrollmentRepository.findByGrade(grade);
        } else {
            enrollments = enrollmentRepository.findAll();
        }
        return enrollments.stream().map(UniversityController::toEnrollmentDto).toList();
    }

    @GetMapping("/reports/course-counts")
    public List<CourseCountDto> getCourseCounts() {
        return enrollmentRepository.countEnrollmentsPerCourse().stream()
                .map(count -> new CourseCountDto(
                        count.getCourseCode(),
                        count.getTitle(),
                        count.getEnrolledCount()))
                .toList();
    }

    private static StudentDto toStudentDto(Student student) {
        return new StudentDto(student.getId(), student.getStudentCode(), student.getFullName(), student.getEmail());
    }

    private static LecturerDto toLecturerDto(Lecturer lecturer) {
        return new LecturerDto(
                lecturer.getId(),
                lecturer.getName(),
                lecturer.getEmail(),
                lecturer.getDepartment().getCode(),
                lecturer.getDepartment().getName());
    }

    private static CourseDto toCourseDto(Course course) {
        return new CourseDto(
                course.getId(),
                course.getCode(),
                course.getTitle(),
                course.getCredits(),
                course.getLecturer().getName(),
                course.getLecturer().getDepartment().getName());
    }

    private static EnrollmentDto toEnrollmentDto(Enrollment enrollment) {
        return new EnrollmentDto(
                enrollment.getId(),
                enrollment.getStudent().getStudentCode(),
                enrollment.getStudent().getFullName(),
                enrollment.getCourse().getCode(),
                enrollment.getCourse().getTitle(),
                enrollment.getGrade());
    }
}
