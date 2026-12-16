package com.evans.employee_api.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.evans.employee_api.model.AppUser;
import com.evans.employee_api.model.Employee;
import com.evans.employee_api.repository.EmployeeRepository;
import com.evans.employee_api.repository.UserRepository;

@Service
public class EmployeeService {

    private final EmployeeRepository employeeRepository;
    private final UserRepository userRepository;
    public EmployeeService(EmployeeRepository employeeRepository, UserRepository userRepository) {
        this.employeeRepository = employeeRepository;
        this.userRepository = userRepository;
    }

    public List<Employee> getEmployees(String username) {
        AppUser user = userRepository.findByUsername(username)
            .orElseThrow(() -> new IllegalStateException("User not found"));
        return employeeRepository.findByUser(user);
    }

    public Employee getEmployeeById(String id, String username) {
        AppUser user = userRepository.findByUsername(username)
            .orElseThrow(() -> new IllegalStateException("User not found"));
        return employeeRepository.findByIdAndUser(id, user).orElse(null);
    }

    public Employee createEmployee(Employee employee, String username) {
        AppUser user = userRepository.findByUsername(username)
        .orElseThrow(() -> new IllegalStateException("User not found"));
        employee.setUser(user);
        return employeeRepository.save(employee);
    }

    public Employee updateEmployee(Employee employee) {
        return employeeRepository.save(employee);
    }

    public void deleteEmployee(String id) {
        employeeRepository.deleteById(id);
    }
}