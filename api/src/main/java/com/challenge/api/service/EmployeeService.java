package com.challenge.api.service;

import com.challenge.api.dto.CreateEmployeeRequest;
import com.challenge.api.model.Employee;
import com.challenge.api.model.EmployeeImp;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

/*
Service Layer for Employee API
Uses a HashMap with the EmplyeeImp as the value and the UUID as the key

Uses some basic validation for the CreateEmployeeRequest  to ensure the request is valid

 */

@Service
public class EmployeeService {

    // ConcurrentHashMap to store employees + O(1) lookup time for getEmployeeByUuid
    // ConcurrentHashMap is thread-safe and provides atomic operations
    private final ConcurrentHashMap<UUID, Employee> employees = new ConcurrentHashMap<>();

    /*
     * Returns all employees
     * @return ArrayList of all employees
     */
    public List<Employee> getAllEmployees() {
        return new ArrayList<>(employees.values());
    }

    /*
     * Returns an employee by UUID
     * @param uuid: UUID of employee
     * @return Employee
     * @throws ResponseStatusException if employee not found
     */
    public Employee getEmployeeByUuid(UUID uuid) {
        Employee employee = employees.get(uuid);
        if (employee == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Employee not found");
        }
        return employee;
    }

    /*
     * Creates a new employee
     * @param request: CreateEmployeeRequest
     * @return Employee
     * @throws ResponseStatusException if request is invalid
     */
    public Employee createEmployee(CreateEmployeeRequest request) {
        validateCreateEmployeeRequest(request);
        Employee employee = EmployeeImp.fromRequest(request);
        employees.put(employee.getUuid(), employee);
        return employee;
    }

    // helper method to validate the CreateEmployeeRequest
    private void validateCreateEmployeeRequest(CreateEmployeeRequest request) {
        if (request == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Request body is required");
        }
        if (isBlank(request.getFirstName())) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "First name is required");
        }
        if (isBlank(request.getLastName())) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Last name is required");
        }
        if (isBlank(request.getEmail())) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Email is required");
        }
        if (request.getContractHireDate() == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Contract hire date is required");
        }
        if (request.getSalary() == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Salary is required");
        }
        if (request.getAge() == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Age is required");
        }
        if (request.getJobTitle() == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Job title is required");
        }
    }

    // helper method to check if a string is blank
    private boolean isBlank(String string) {
        return string == null || string.trim().isEmpty();
    }
}
