package com.example.coursemanagementsystem.services.impl;
import com.example.coursemanagementsystem.exceptions.ResourceNotFoundException;
import com.example.coursemanagementsystem.models.Enrollment;
import com.example.coursemanagementsystem.repositories.ICourseRepo;
import com.example.coursemanagementsystem.repositories.IEnrollmentRepo;
import com.example.coursemanagementsystem.repositories.IInstructorRepo;
import com.example.coursemanagementsystem.services.ICourseService;
import com.example.coursemanagementsystem.services.IEnrollmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EnrollmentService implements IEnrollmentService {
    private final IEnrollmentRepo EnrollmentRepo;
    private final ICourseRepo CourseRepo;

    @Autowired
    public EnrollmentService(IEnrollmentRepo enrollmentRepo, ICourseRepo courseRepo) {
        EnrollmentRepo = enrollmentRepo;
        CourseRepo = courseRepo;
    }

    @Override
    public List<Enrollment> getAll() {
        return EnrollmentRepo.findAll();
    }

    @Override
    public Enrollment getById(Integer id) {
        return  EnrollmentRepo.findById(id).orElseThrow(()-> new ResourceNotFoundException("Enrollment not found"));
    }
    @Override
    public Enrollment create(Enrollment Enrollment) {
        if  (Enrollment == null || CourseRepo.findById(Enrollment.getCourseId()) == null)
            return null;
        return EnrollmentRepo.create(Enrollment);
    }
    @Override
    public Enrollment update(Integer id, Enrollment Enrollment) {
        return  EnrollmentRepo.update(id, Enrollment).orElseThrow(()-> new ResourceNotFoundException("Enrollment not found"));
    }

    @Override
    public Enrollment deleteById(Integer id) {
        return  EnrollmentRepo.deleteById(id).orElseThrow(()-> new ResourceNotFoundException("Enrollment not found"));
    }
}
