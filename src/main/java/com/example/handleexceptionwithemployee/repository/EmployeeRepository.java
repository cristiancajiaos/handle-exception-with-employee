package com.example.handleexceptionwithemployee.repository;

import com.example.handleexceptionwithemployee.entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EmployeeRepository extends JpaRepository<Employee, Long> {

}
