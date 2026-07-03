package com.example.coursemanagementsystem.services.impl;

import com.example.coursemanagementsystem.exceptions.ResourceNotFoundException;
import com.example.coursemanagementsystem.models.Course;
import com.example.coursemanagementsystem.models.Instructor;
import com.example.coursemanagementsystem.repositories.IInstructorRepo;
import com.example.coursemanagementsystem.repositories.impl.InstructorRepo;
import com.example.coursemanagementsystem.services.IInstructorService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class InstructorService implements IInstructorService {
    private final IInstructorRepo instructorRepo;

    public InstructorService(IInstructorRepo instructorRepo) {
        this.instructorRepo = instructorRepo;
    }

    @Override
    public List<Instructor> getAll() {
        return instructorRepo.findAll();
    }

    @Override
    public Instructor getById(Integer id) {
        //nhận xử lí exception từ repo sau đó ném tiếp lên tầng Controller xử lý
        return instructorRepo.findById(id).orElseThrow(()->new ResourceNotFoundException("Instructor not found"));
    }
    @Override
    public Instructor create(Instructor Instructor) {
        return instructorRepo.create(Instructor);
    }
    @Override
    public Instructor update(Integer id, Instructor Instructor) {
        return  instructorRepo.update(id, Instructor).orElseThrow(()->new ResourceNotFoundException("Instructor not found"));
    }

    @Override
    public Instructor deleteById(Integer id) {
        return  instructorRepo.deleteById(id).orElseThrow(()->new ResourceNotFoundException("Instructor not found"));
    }
}
