package com.example.coursemanagementsystem.repositories;

import com.example.coursemanagementsystem.models.Course;

import java.util.List;
import java.util.Optional;

public interface ICourseRepo {
    List<Course> findAll();
    Optional<Course> findById(Integer id);
    Course create(Course course);
    Optional<Course> update(Integer id, Course course);
    Optional<Course> deleteById(Integer id);
}
