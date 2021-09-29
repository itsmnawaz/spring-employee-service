package com.techvista.assignment.service;

import com.techvista.assignment.model.Employee;
import com.techvista.assignment.repository.EmployeeRepository;
import io.swagger.models.auth.In;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class EmployeeService {

    @Autowired
    private EmployeeRepository employeeRepository;

    public Page<Employee> findEmployees(Integer pageNumber, Integer pageSize) {
        Pageable pageable = PageRequest.of(pageNumber, pageSize);
        Page<Employee> employees = employeeRepository.findAll(pageable);
        return employees;
        //return employees.getContent();
    }

    public Optional<Employee> findEmployee(Long employeeId) {
        return employeeRepository.findById(employeeId);
    }

    public Employee createEmployee(Employee employee) {
        return employeeRepository.save(employee);
    }

    public Employee updateEmployee(Long employeeId, Employee employee) {
        Optional<Employee> emp = employeeRepository.findById(employeeId);
        employee.setEmployeeId(employeeId);
        if(emp.isPresent())
            return employeeRepository.save(employee);
        else
            return null;
    }

    public Employee deleteEmployee(Long employeeId) {
        Optional<Employee> employee = employeeRepository.findById(employeeId);
        if(employee.isPresent()) {
            employeeRepository.deleteById(employeeId);
            return employee.get();
        }
        else
            return null;
    }
}
