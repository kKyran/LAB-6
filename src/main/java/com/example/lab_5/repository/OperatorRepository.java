package com.example.lab_5.repository;

import com.example.lab_5.entity.Operator;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OperatorRepository extends JpaRepository<Operator, Long> {
    // Қосымша фильтрлеу қажет болса:
    // List<Operator> findByDepartment(String department);
}
