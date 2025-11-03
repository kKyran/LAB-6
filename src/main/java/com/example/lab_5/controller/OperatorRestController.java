package com.example.lab_5.controller;

import com.example.lab_5.entity.Operator;
import com.example.lab_5.entity.Request;
import com.example.lab_5.service.MyService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/operators")
public class OperatorRestController {

    private final MyService service;

    public OperatorRestController(MyService service) {
        this.service = service;
    }

    @GetMapping
    public List<Operator> getAllOperators() {
        return service.getAllOperators();
    }

    @PostMapping
    public Operator addOperator(@RequestBody Operator operator) {
        service.saveOperator(operator);
        return operator;
    }

    @PutMapping("/{operatorId}/assign/{requestId}")
    public Request assignOperatorToRequest(
            @PathVariable Long operatorId,
            @PathVariable Long requestId) {

        Request request = service.getRequestById(requestId);
        Operator operator = service.getOperatorById(operatorId);

        if (request != null && operator != null) {
            request.getOperators().add(operator);
            request.setHandled(true);
            service.saveRequest(request);
        }
        return request;
    }
}
