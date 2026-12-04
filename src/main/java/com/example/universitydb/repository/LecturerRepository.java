package com.example.universitydb.repository;

import com.example.universitydb.model.Lecturer;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LecturerRepository extends JpaRepository<Lecturer, Long> {

    List<Lecturer> findByDepartmentCode(String deptCode);
}
