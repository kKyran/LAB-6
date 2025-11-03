package com.example.lab_5.controller;

import com.example.lab_5.entity.Course;
import com.example.lab_5.service.MyService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/courses")
public class CourseRestController {

    private final MyService service;

    public CourseRestController(MyService service) {
        this.service = service;
    }

    @GetMapping
    public List<Course> getAllCourses() {
        return service.getAllCourses();
    }

    @PostMapping
    public Course addCourse(@RequestBody Course course) {
        service.saveCourse(course);
        return course;
    }

    @DeleteMapping("/{id}")
    public String deleteCourse(@PathVariable Long id) {
        service.deleteRequest(id);
        return "Course deleted successfully (ID: " + id + ")";
    }
}
