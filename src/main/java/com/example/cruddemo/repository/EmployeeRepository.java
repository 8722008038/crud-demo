package com.example.cruddemo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.cruddemo.model.Employee;

public interface EmployeeRepository extends JpaRepository<Employee, Long> {
}
