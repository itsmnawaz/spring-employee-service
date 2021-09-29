package com.techvista.assignment.controller;

import com.techvista.assignment.model.Employee;
import com.techvista.assignment.service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/employees")
public class EmployeeController {

    @Autowired
    private EmployeeService employeeService;

    @GetMapping
    public Page<Employee> findEmployees(
            @RequestParam("page") Integer pageNumber,
            @RequestParam("size") Integer pageSize) {
        return employeeService.findEmployees(pageNumber, pageSize);
    }

    @GetMapping("/{id}")
    public Optional<Employee> findEmployee(@PathVariable("id") Long employeeId) {
        return employeeService.findEmployee(employeeId);
    }

    @PostMapping
    public Employee createEmployee(@Valid @RequestBody Employee employee) {
        return employeeService.createEmployee(employee);
    }

    @PutMapping("/{id}")
    public Employee updateEmployee(
            @PathVariable("id") Long employeeId,
            @Valid @RequestBody Employee employee
    ) {
        return employeeService.updateEmployee(employeeId, employee);
    }

    @DeleteMapping("/{id}")
    public Employee deleteEmployee(@PathVariable("id") Long employeeId) {
        return employeeService.deleteEmployee(employeeId);
    }
}
