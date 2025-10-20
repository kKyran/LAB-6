package com.example.lab_5.controller;

import com.example.lab_5.entity.Request;
import com.example.lab_5.service.MyService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class MyController {

    private final MyService service;

    public MyController(MyService service) {
        this.service = service;
    }

    @GetMapping("/")
    public String allRequests(Model model) {
        model.addAttribute("requests", service.getAll());
        return "index";
    }

    @GetMapping("/new")
    public String newRequests(Model model) {
        model.addAttribute("requests", service.getByHandled(false));
        return "pending_requests";
    }

    @GetMapping("/processed")
    public String processedRequests(Model model) {
        model.addAttribute("requests", service.getByHandled(true));
        return "processed_requests";
    }

    @GetMapping("/add")
    public String addForm(Model model) {
        model.addAttribute("request", new Request());
        return "add_request";
    }

    @PostMapping("/add")
    public String addRequest(@ModelAttribute Request request) {
        service.save(request);
        return "redirect:/";
    }

    @GetMapping("/request/{id}")
    public String viewRequest(@PathVariable Long id, Model model) {
        model.addAttribute("request", service.getById(id));
        return "request_detail";
    }

    @PostMapping("/request/{id}/process")
    public String processRequest(@PathVariable Long id) {
        Request req = service.getById(id);
        if (req != null) {
            req.setHandled(true);
            service.save(req);
        }
        return "redirect:/";
    }

    @PostMapping("/request/{id}/delete")
    public String deleteRequest(@PathVariable Long id) {
        service.delete(id);
        return "redirect:/";
    }
}
