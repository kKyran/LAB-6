package com.example.lab_5.service;

import com.example.lab_5.entity.*;
import com.example.lab_5.repository.*;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MyService {

    private final MyRepository requestRepository;
    private final CourseRepository courseRepository;
    private final OperatorRepository operatorRepository;

    public MyService(MyRepository requestRepository,
                     CourseRepository courseRepository,
                     OperatorRepository operatorRepository) {
        this.requestRepository = requestRepository;
        this.courseRepository = courseRepository;
        this.operatorRepository = operatorRepository;
    }

    // ===================== REQUESTS =====================
    public List<Request> getAllRequests() {
        return requestRepository.findAll();
    }

    public List<Request> getRequestsByHandled(boolean handled) {
        return requestRepository.findByHandled(handled);
    }

    public Request getRequestById(Long id) {
        return requestRepository.findById(id).orElse(null);
    }

    public void saveRequest(Request request) {
        requestRepository.save(request);
    }

    public void deleteRequest(Long id) {
        requestRepository.deleteById(id);
    }

    // ===================== COURSES =====================
    public List<Course> getAllCourses() {
        return courseRepository.findAll();
    }

    public Course getCourseById(Long id) {
        return courseRepository.findById(id).orElse(null);
    }

    public void saveCourse(Course course) {
        courseRepository.save(course);
    }

    // ===================== OPERATORS =====================
    public List<Operator> getAllOperators() {
        return operatorRepository.findAll();
    }

    public Operator getOperatorById(Long id) {
        return operatorRepository.findById(id).orElse(null);
    }

    public void saveOperator(Operator operator) {
        operatorRepository.save(operator);
    }

    public List<Operator> getOperatorsByIds(List<Long> ids) {
        return operatorRepository.findAllById(ids);
    }
}
