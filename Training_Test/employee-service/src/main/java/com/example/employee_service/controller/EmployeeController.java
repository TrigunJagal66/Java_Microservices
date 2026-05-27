package com.example.employee_service.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import com.example.employee_service.model.Employee;

@RestController
public class EmployeeController {

    @GetMapping("/employee/{id}")
    public Employee getEmployee(@PathVariable int id) {

        return new Employee(id, "Anurag", 1000);
    }
}