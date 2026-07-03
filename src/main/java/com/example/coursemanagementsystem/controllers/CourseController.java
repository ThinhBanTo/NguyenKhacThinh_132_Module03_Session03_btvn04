package com.example.coursemanagementsystem.controllers;

import com.example.coursemanagementsystem.dto.response.ApiResponse;
import com.example.coursemanagementsystem.exceptions.ResourceNotFoundException;
import com.example.coursemanagementsystem.models.Course;
import com.example.coursemanagementsystem.services.ICourseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("courses")
public class CourseController {
    private final ICourseService courseService;

    @Autowired
    public CourseController(ICourseService courseService) {
        this.courseService = courseService;
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<Course>>> findAll() {
        List<Course> courses = courseService.getAll();
        if (courses.isEmpty()) return ResponseEntity.noContent().build();
        return ResponseEntity.ok(new ApiResponse<>(true, "List of courses successfully!", courses));
    }

    @GetMapping("{id}")
    public ResponseEntity<ApiResponse<Course>> findById(@PathVariable Integer id) {
        try {
            Course course = courseService.getById(id);
            return ResponseEntity.ok(new ApiResponse<>(true, "Course successfully!", course));
        } catch (ResourceNotFoundException e) {
            return new ResponseEntity<>(new ApiResponse<>(false, e.getMessage(), null), HttpStatus.NOT_FOUND);
        }

    }

    @PostMapping
    public ResponseEntity<ApiResponse<Course>> create(@RequestBody Course course) {
        Course course1 = courseService.create(course);
        if (course1 == null) {
            return new ResponseEntity<>(new ApiResponse<>(false, "Course cant be created!", null), HttpStatus.NOT_FOUND);
        }
        return ResponseEntity.status(HttpStatus.CREATED).body(new ApiResponse<>(true, "Create course successfully!", course));
    }

    @PutMapping("{id}")
    public ResponseEntity<ApiResponse<Course>> update(@PathVariable Integer id, @RequestBody Course course) {
        try {
            Course course1 = courseService.update(id, course);
            return ResponseEntity.ok(new ApiResponse<>(true, "Update course successfully!", course));
        } catch (ResourceNotFoundException e) {
            return new ResponseEntity<>(new ApiResponse<>(false, e.getMessage(), null), HttpStatus.NOT_FOUND);
        }
    }

    @DeleteMapping("{id}")
    public ResponseEntity<ApiResponse<Course>> delete(@PathVariable Integer id) {
        try {
            Course course1 = courseService.deleteById(id);
            return ResponseEntity.ok(new ApiResponse<>(true, "Delete course successfully!", course1));
        } catch (ResourceNotFoundException e) {
            return new ResponseEntity<>(new ApiResponse<>(false, e.getMessage(), null), HttpStatus.NOT_FOUND);
        }
    }
}
