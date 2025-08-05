package com.example.handleexceptionwithemployee.controller;

import com.example.handleexceptionwithemployee.record.EmployeeDTO;
import com.example.handleexceptionwithemployee.service.EmployeeService;
import java.util.List;
import java.util.Optional;
import org.apache.coyote.Response;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.graphql.GraphQlProperties.Http;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

@CrossOrigin(origins = "http://localhost:4200")
@RestController
@RequestMapping("/employees")
public class EmployeeController {

  @Autowired
  private EmployeeService employeeService;

  public EmployeeController(
      EmployeeService employeeService) {
    this.employeeService = employeeService;
  }

  @GetMapping
  public List<EmployeeDTO> getAllEmployees() {
    return employeeService.getAllEmployees();
  }

  @GetMapping("/{id}")
  public ResponseEntity<EmployeeDTO> getEmployeeById(@PathVariable Long id) {
    Optional<EmployeeDTO> employee = employeeService.getEmployeeById(id);
    return employee.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
  }

  @PostMapping
  public ResponseEntity<String> createEmployee(@RequestBody EmployeeDTO employeeDTO) {
    try {
      EmployeeDTO createdEmployee = employeeService.createEmployee(employeeDTO);
      return new ResponseEntity<String>("Empleado creado exitosamente", HttpStatus.CREATED);
    } catch (Exception e) {
      System.err.println("Error: " + e);
      return new ResponseEntity<String>(e.toString(), HttpStatus.BAD_REQUEST);
    }
  }

  @PutMapping("/{id}")
  public ResponseEntity<String> updateEmployee(@PathVariable Long id, @RequestBody EmployeeDTO employeeDTO) {
    try {
      EmployeeDTO updatedEmployee = employeeService.updateEmployee(id, employeeDTO);
      return new ResponseEntity<String>("Empleado editado exitosamente", HttpStatus.OK);
    } catch (Exception e) {
      System.err.println("Error: " + e);
      return new ResponseEntity<String>(e.toString(), HttpStatus.BAD_REQUEST);
    }
  }

  @DeleteMapping("/{id}")
  public ResponseEntity<String> deleteEmployee(@PathVariable Long id) {
    try {
      EmployeeDTO deletedEmployee = employeeService.deleteEmployee(id);
      return new ResponseEntity<String>("Empleado eliminado exitosamente", HttpStatus.OK);
    } catch (Exception e) {
      System.err.println("Error: " + e);
      return new ResponseEntity<String>(e.toString(), HttpStatus.BAD_REQUEST);
    }
  }
}
