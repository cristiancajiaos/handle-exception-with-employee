package com.example.handleexceptionwithemployee.serviceimpl;

import com.example.handleexceptionwithemployee.record.EmployeeDTO;
import java.util.List;
import java.util.Optional;

public interface EmployeeServiceImpl {

  EmployeeDTO createEmployee(EmployeeDTO employeeDTO);

  List<EmployeeDTO> getAllEmployees();

  Optional<EmployeeDTO> getEmployeeById(Long id);

  EmployeeDTO updateEmployee(Long id, EmployeeDTO employeeDTO);

  EmployeeDTO deleteEmployee(Long id);

}
