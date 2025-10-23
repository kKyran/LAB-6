package com.example.lab_5.repository;

import com.example.lab_5.entity.Course;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CourseRepository extends JpaRepository<Course, Long> {
    // Қосымша сұраныстар қажет болса, мысалы:
    // List<Course> findByPriceLessThan(int price);
}
