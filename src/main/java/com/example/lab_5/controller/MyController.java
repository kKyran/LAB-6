package com.example.lab_5.controller;

import com.example.lab_5.entity.Course;
import com.example.lab_5.entity.Operator;
import com.example.lab_5.entity.Request;
import com.example.lab_5.service.MyService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@Controller
public class MyController {

    private final MyService service;

    public MyController(MyService service) {
        this.service = service;
    }

    // --------------------- 🏠 Басты бет ---------------------
    @GetMapping("/")
    public String allRequests(Model model) {
        model.addAttribute("requests", service.getAllRequests());
        return "index";
    }

    // --------------------- 🆕 Жаңа өтініштер ---------------------
    @GetMapping("/new")
    public String newRequests(Model model) {
        model.addAttribute("requests", service.getRequestsByHandled(false));
        return "pending_requests";
    }

    // --------------------- ✅ Өңделген өтініштер ---------------------
    @GetMapping("/processed")
    public String processedRequests(Model model) {
        model.addAttribute("requests", service.getRequestsByHandled(true));
        return "processed_requests";
    }

    // --------------------- ➕ Өтініш қосу беті ---------------------
    @GetMapping("/add")
    public String addForm(Model model) {
        model.addAttribute("request", new Request());
        model.addAttribute("courses", service.getAllCourses()); // Курстар тізімі
        return "add_request";
    }

    // --------------------- 💾 Өтінішті сақтау ---------------------
    @PostMapping("/add")
    public String addRequest(@ModelAttribute Request request, @RequestParam Long courseId) {
        Course selectedCourse = service.getCourseById(courseId);
        request.setCourse(selectedCourse);
        service.saveRequest(request);
        return "redirect:/";
    }

    // --------------------- 🔍 Өтінішті көру ---------------------
    @GetMapping("/request/{id}")
    public String viewRequest(@PathVariable Long id, Model model) {
        Request req = service.getRequestById(id);
        model.addAttribute("request", req);
        model.addAttribute("operators", service.getAllOperators()); // ✅ операторлар тізімі
        return "request_detail";
    }


    // --------------------- ⚙️ Өңдеу (оператор тағайындау беті) ---------------------


    // --------------------- 👥 Операторларды өтінішке тағайындау ---------------------
    @PostMapping("/request/{id}/assign")
    public String assignOperators(@PathVariable Long id, @RequestParam List<Long> operatorIds) {
        Request req = service.getRequestById(id);
        if (req != null) {
            List<Operator> selectedOperators = service.getOperatorsByIds(operatorIds);
            req.setOperators(selectedOperators);
            req.setHandled(true);
            service.saveRequest(req);
        }
        return "redirect:/request/" + id;
    }


    // --------------------- ❌ Өтінішті жою ---------------------
    @PostMapping("/request/{id}/delete")
    public String deleteRequest(@PathVariable Long id) {
        service.deleteRequest(id);
        return "redirect:/";
    }

    // --------------------- 📘 Курстарды көру ---------------------
    @GetMapping("/courses")
    public String allCourses(Model model) {
        model.addAttribute("courses", service.getAllCourses());
        model.addAttribute("course", new Course());
        return "courses";
    }

    // --------------------- ➕ Курс қосу ---------------------
    @PostMapping("/courses/add")
    public String addCourse(@ModelAttribute Course course) {
        service.saveCourse(course);
        return "redirect:/courses";
    }

    // --------------------- 🧑‍💻 Операторлар беті ---------------------
    @GetMapping("/operators")
    public String allOperators(Model model) {
        model.addAttribute("operators", service.getAllOperators());
        model.addAttribute("operator", new Operator());
        return "operators";
    }

    // --------------------- ➕ Оператор қосу ---------------------
    @PostMapping("/operators/add")
    public String addOperator(@ModelAttribute Operator operator) {
        service.saveOperator(operator);
        return "redirect:/operators";
    }
    @PostMapping("/request/{requestId}/remove-operator/{operatorId}")
    public String removeOperatorFromRequest(@PathVariable Long requestId, @PathVariable Long operatorId) {
        Request request = service.getRequestById(requestId);
        if (request != null && request.getOperators() != null) {
            request.getOperators().removeIf(op -> op.getId().equals(operatorId));
            service.saveRequest(request);
        }
        return "redirect:/request/" + requestId;
    }

}
