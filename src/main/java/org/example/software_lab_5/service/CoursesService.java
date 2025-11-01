package org.example.software_lab_5.service;

import org.example.software_lab_5.entity.Courses;
import org.example.software_lab_5.repository.CoursesRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CoursesService {

    @Autowired
    private CoursesRepository repository;

    public List<Courses> findAll() {
        return repository.findAll();
    }

    public Courses save(Courses course) {
        return repository.save(course);
    }
}
