package org.example.software_lab_5.repository;


import org.example.software_lab_5.entity.Courses;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CoursesRepository extends JpaRepository<Courses, Long> { }
