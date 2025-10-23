package com.example.lab_5.repository;

import com.example.lab_5.entity.Request;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface MyRepository extends JpaRepository<Request, Long> {
    List<Request> findByHandled(boolean handled);
}

