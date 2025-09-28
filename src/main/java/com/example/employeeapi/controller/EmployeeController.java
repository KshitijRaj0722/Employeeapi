package com.example.employeeapi.controller;

import com.example.employeeapi.model.Employee;
import com.example.employeeapi.repository.EmployeeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
public class EmployeeController {
    @Autowired
    private EmployeeRepository repository;

    @GetMapping("/")
    public String showForm() {
        return "index"; // shows index.html form
    }

    @PostMapping("/addEmployee")
    public String addEmployee(Employee employee) {
        repository.save(employee);
        return "redirect:/displayAll";  // after form submission, show all employees
    }

    @GetMapping("/displayAll")
    public String displayAllEmployees(Model model) {
        List<Employee> employees = repository.findAll();
        model.addAttribute("employees", employees);
        return "employees"; // another HTML page to show list
    }

    @GetMapping("/display/{id}")
    @ResponseBody
    public Employee displayEmployee(@PathVariable String id) {
        return repository.findById(id).orElse(null);
    }
}
