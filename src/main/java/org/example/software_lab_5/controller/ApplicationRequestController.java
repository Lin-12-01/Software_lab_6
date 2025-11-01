package org.example.software_lab_5.controller;

import org.example.software_lab_5.entity.ApplicationRequest;
import org.example.software_lab_5.service.ApplicationRequestService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@Controller
public class ApplicationRequestController {

    private final ApplicationRequestService service;

    public ApplicationRequestController(ApplicationRequestService service) {
        this.service = service;
    }

    @GetMapping("/")
    public String listAll(Model model) {
        model.addAttribute("requests", service.findAll());
        return "list";
    }

    @GetMapping("/pending")
    public String listPending(Model model) {
        model.addAttribute("requests", service.findPending());
        return "pending";
    }

    @GetMapping("/processed")
    public String listProcessed(Model model) {
        List<ApplicationRequest> requests = service.findAll();
        for (ApplicationRequest r : requests) {
            r.getOperators().size();
        }
        model.addAttribute("requests", service.findProcessed());
        return "processed";
    }

    @GetMapping("/new")
    public String newRequestForm(Model model) {
        model.addAttribute("request", new ApplicationRequest());
        model.addAttribute("courses", service.getAllCourses());
        return "form";
    }

    @PostMapping("/save")
    public String saveRequest(@ModelAttribute ApplicationRequest request) {
        service.save(request);
        return "redirect:/";
    }

    @GetMapping("/edit/{id}")
    public String editRequestForm(@PathVariable Long id, Model model) {
        service.findById(id).ifPresent(r -> model.addAttribute("request", r));
        model.addAttribute("courses", service.getAllCourses());
        return "form";
    }

    @GetMapping("/view/{id}")
    public String viewRequest(@PathVariable Long id, Model model) {
        service.findById(id).ifPresent(r -> model.addAttribute("request", r));
        return "view";
    }

    @GetMapping("/assign/{id}")
    public String assignOperatorsForm(@PathVariable Long id, Model model) {
        ApplicationRequest request = service.findById(id).orElseThrow();
        model.addAttribute("request", request);
        model.addAttribute("operators", service.getAllOperators());
        return "assign";
    }

    @PostMapping("/assign/{id}")
    public String assignOperators(@PathVariable Long id, @RequestParam List<Long> operatorIds) {
        service.assignOperatorsToRequest(id, operatorIds);
        return "redirect:/view/" + id;
    }

    @PostMapping("/delete/{id}")
    public String deleteRequest(@PathVariable Long id) {
        service.deleteById(id);
        return "redirect:/";
    }
}
