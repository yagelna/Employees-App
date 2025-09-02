package com.yagel.employees.services;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.yagel.employees.dtos.EmployeeRequestDto;
import com.yagel.employees.dtos.EmployeeResponseDto;
import com.yagel.employees.entities.Employee;
import com.yagel.employees.repositories.EmployeeRepository;

@Service
public class EmployeeService {

    private final EmployeeRepository employeeRepository;

    public EmployeeService(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }   

    public List<EmployeeResponseDto> getAll() {
        return employeeRepository.findAll().stream()
                .map(employee -> new EmployeeResponseDto(employee.getId(), employee.getFirstName(), employee.getLastName(), employee.getEmail()))
                .toList();
    }
    public EmployeeResponseDto create(EmployeeRequestDto r) {
        if (employeeRepository.existsByEmail(r.getEmail())) { 
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Email already in use: " + r.getEmail());
        }
        var employee = fromDto(r); 
        var savedEmployee = employeeRepository.save(employee); 
        return toDto(savedEmployee);
    }

    public EmployeeResponseDto update(Long id, EmployeeRequestDto r) {
        var existingEmployee = employeeRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Employee not found with id: " + id));

        if (!existingEmployee.getEmail().equals(r.getEmail()) && employeeRepository.existsByEmail(r.getEmail())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Email already in use: " + r.getEmail());
        }

        existingEmployee.setFirstName(r.getFirstName());
        existingEmployee.setLastName(r.getLastName());
        existingEmployee.setEmail(r.getEmail());

        var updatedEmployee = employeeRepository.save(existingEmployee);
        return toDto(updatedEmployee);
    }

    public EmployeeResponseDto getByEmail(String email) {
        var employee = employeeRepository.findByEmail(email)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Employee not found with email: " + email));
        return new EmployeeResponseDto(employee.getId(), employee.getFirstName(), employee.getLastName(), employee.getEmail());
    }

    // helpers
    private EmployeeResponseDto toDto(Employee employee) {
        return new EmployeeResponseDto(employee.getId(), employee.getFirstName(), employee.getLastName(), employee.getEmail());
    }
    private Employee fromDto(EmployeeRequestDto dto) {
        return new Employee(dto.getFirstName(), dto.getLastName(), dto.getEmail());
    }
}