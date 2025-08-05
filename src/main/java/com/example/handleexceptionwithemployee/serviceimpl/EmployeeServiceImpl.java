package com.example.handleexceptionwithemployee.serviceimpl;

import com.example.handleexceptionwithemployee.record.EmployeeDTO;
import java.util.List;

public interface EmployeeServiceImpl {

  EmployeeDTO createEmployee(EmployeeDTO employeeDTO);

  List<EmployeeDTO> getAllEmployees();

}
