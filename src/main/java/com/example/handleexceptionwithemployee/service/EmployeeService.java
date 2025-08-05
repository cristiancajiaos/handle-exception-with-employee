package com.example.handleexceptionwithemployee.service;

import com.example.handleexceptionwithemployee.entity.Employee;
import com.example.handleexceptionwithemployee.record.EmployeeDTO;
import com.example.handleexceptionwithemployee.repository.EmployeeRepository;
import com.example.handleexceptionwithemployee.serviceimpl.EmployeeServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class EmployeeService implements EmployeeServiceImpl {

  @Autowired
  private EmployeeRepository employeeRepository;

  public EmployeeService(
      EmployeeRepository employeeRepository) {
    this.employeeRepository = employeeRepository;
  }

  @Override
  public EmployeeDTO createEmployee(EmployeeDTO employeeDTO) {
    Employee employee = convertToEntity(employeeDTO);
    Employee savedEmployee = employeeRepository.save(employee);
    return convertToDTO(savedEmployee);
  }

  private Employee convertToEntity(EmployeeDTO employeeDTO) {
    Employee employee = new Employee();
    employee.setEmployeeId(employeeDTO.employeeId());
    employee.setEmployeeName(employeeDTO.employeeName());
    employee.setEmail(employeeDTO.email());
    employee.setPhoneNumber(employeeDTO.phoneNumber());
    return employee;
  }

  private EmployeeDTO convertToDTO(Employee employee) {
    return new EmployeeDTO(employee.getEmployeeId(), employee.getEmployeeName(), employee.getEmail(), employee.getPhoneNumber());
  }
}
