package com.yagel.employees.controllers;

import org.springframework.web.bind.annotation.RestController;
import com.yagel.employees.dtos.EmployeeRequestDto;
import com.yagel.employees.dtos.EmployeeResponseDto;
import com.yagel.employees.services.EmployeeService;
import java.util.List;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

@CrossOrigin(origins = "http://localhost:5173")
@RestController
@RequestMapping("/api/employees")
public class EmployeeController {

    private final EmployeeService employeeService;

    public EmployeeController(EmployeeService service) {
        this.employeeService = service;
    }

    @GetMapping
    public List<EmployeeResponseDto> getAll() {
        return employeeService.getAll();
    }

    @GetMapping(params = "email")
    public EmployeeResponseDto getByEmail(@RequestParam String email) {
        return employeeService.getByEmail(email);
    }

    @PostMapping
    public EmployeeResponseDto create(@RequestBody EmployeeRequestDto employeeRequest) {
        return employeeService.create(employeeRequest);
    }


    @PutMapping("/{id}")
    public EmployeeResponseDto update(@PathVariable Long id, @RequestBody EmployeeRequestDto r) {
        return employeeService.update(id, r);
    }
}


    
