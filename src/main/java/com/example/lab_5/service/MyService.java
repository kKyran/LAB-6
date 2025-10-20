package com.example.lab_5.service;

import com.example.lab_5.entity.Request;
import com.example.lab_5.repository.MyRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class MyService {

    private final MyRepository repository;

    public MyService(MyRepository repository) {
        this.repository = repository;
    }

    public List<Request> getAll() {
        return repository.findAll();
    }

    public List<Request> getByHandled(boolean handled) {
        return repository.findByHandled(handled);
    }

    public Request getById(Long id) {
        return repository.findById(id).orElse(null);
    }

    public void save(Request request) {
        repository.save(request);
    }

    public void delete(Long id) {
        repository.deleteById(id);
    }
}
