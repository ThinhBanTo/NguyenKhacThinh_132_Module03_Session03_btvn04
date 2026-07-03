package com.example.coursemanagementsystem.repositories;

import com.example.coursemanagementsystem.models.Course;
import com.example.coursemanagementsystem.models.Instructor;

import java.util.List;
import java.util.Optional;

public interface IInstructorRepo {
    List<Instructor> findAll();
    Optional<Instructor> findById(Integer id);
    Instructor create(Instructor instructor);
    Optional<Instructor> update(Integer id, Instructor instructor);
    Optional<Instructor> deleteById(Integer id);
}
