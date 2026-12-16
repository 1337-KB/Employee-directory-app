package com.evans.employee_api.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.evans.employee_api.model.AppUser;
import com.evans.employee_api.model.Employee;

public interface EmployeeRepository extends JpaRepository<Employee, String> {
    List<Employee> findByUser(AppUser user);
    Optional<Employee> findByIdAndUser(String id, AppUser user);
    
}
