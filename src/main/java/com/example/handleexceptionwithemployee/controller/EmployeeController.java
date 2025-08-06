package com.example.handleexceptionwithemployee.controller;

import com.example.handleexceptionwithemployee.record.EmployeeDTO;
import com.example.handleexceptionwithemployee.response.Response;
import com.example.handleexceptionwithemployee.service.EmployeeService;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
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
  public ResponseEntity<Response> getAllEmployees() {
    List<Object> allEmployees = new ArrayList<>();
    try {
      allEmployees = Collections.singletonList(employeeService.getAllEmployees());
      return new ResponseEntity<>(new Response("Employees", allEmployees, Boolean.TRUE), HttpStatus.OK);
    } catch (Exception ex) {
      return new ResponseEntity<>(new Response(ex.getMessage(), allEmployees, Boolean.FALSE), HttpStatus.BAD_REQUEST);
    }
  }

  @GetMapping("/{id}")
  public ResponseEntity<Response> getEmployeeById(@PathVariable Long id) {
    List<Object> employees = new ArrayList<>();
    try {
      Optional<EmployeeDTO> employee = Optional.of(
          employeeService.getEmployeeById(id).orElseThrow());
      employees.add(employee);
      return new ResponseEntity<>(new Response("Empleado encontrado exitosamente", employees, Boolean.TRUE), HttpStatus.OK);
    } catch (Exception ex) {
      System.err.println("Error: " + ex);
      return new ResponseEntity<>(new Response(ex.getMessage(), employees, Boolean.FALSE), HttpStatus.NOT_FOUND);
    }
  }

  @PostMapping
  public ResponseEntity<Response> createEmployee(@RequestBody EmployeeDTO employeeDTO) {
    List<Object> employees = new ArrayList<>();
    try {
      EmployeeDTO createdEmployee = employeeService.createEmployee(employeeDTO);
      employees.add(createdEmployee);
      return new ResponseEntity<>(new Response("Empleado añadido exitosamente", employees, Boolean.TRUE),
          HttpStatus.CREATED);
    } catch (Exception ex) {
      return new ResponseEntity<>(new Response(ex.getMessage(), employees, Boolean.FALSE), HttpStatus.BAD_REQUEST);
    }
  }

  @PutMapping("/{id}")
  public ResponseEntity<Response> updateEmployee(@PathVariable Long id, @RequestBody EmployeeDTO employeeDTO) {
    List<Object> employees = new ArrayList<>();
    try {
      EmployeeDTO updatedEmployee = employeeService.updateEmployee(id, employeeDTO);
      employees.add(updatedEmployee);
      return new ResponseEntity<>(new Response("Empleado editado exitosamente", employees, Boolean.TRUE), HttpStatus.OK);
    } catch (Exception ex) {
      System.err.println("Error: " + ex);
      return new ResponseEntity<>(new Response(ex.getMessage(), employees, Boolean.FALSE), HttpStatus.BAD_REQUEST);
    }
  }

  @DeleteMapping("/{id}")
  public ResponseEntity<Response> deleteEmployee(@PathVariable Long id) {
    List<Object> employees = new ArrayList<>();
    try {
      EmployeeDTO deletedEmployee = employeeService.deleteEmployee(id);
      employees.add(deletedEmployee);
      return new ResponseEntity<>(new Response("Empleado eliminado exitosamente", employees, Boolean.TRUE), HttpStatus.OK);
    } catch (Exception ex) {
      System.err.println("Error: " + ex);
      return new ResponseEntity<>(new Response(ex.getMessage(), employees, Boolean.FALSE), HttpStatus.NOT_FOUND);
    }
  }
}
