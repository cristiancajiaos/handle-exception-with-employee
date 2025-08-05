package com.example.handleexceptionwithemployee.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

@Entity
@Table(name = "employees")
public class Employee {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long employeeId;

  @Column(name = "employee_name", nullable = false, unique = true)
  @NotNull(message = "El nombre no puede estar en blanco")
  @Pattern(regexp = "^[A-Za-z0-9 ]*$", message = "Solo se pueden ingresar letras, números, y espacios.")
  private String employeeName;

  @Column(name = "email")
  @Email(message = "El correo ingresado es inválido")
  @NotNull(message = "El correo ingresado no puede estar en blanco")
  private String email;

  @Column(name = "phone_number")
  @Pattern(regexp = "^\\d{10}$", message = "El número ingresado debe ser de largo de 10 dígitos")
  @NotNull(message = "El número de teléfono no puede estar en blanco")
  private String phoneNumber;

  @CreationTimestamp
  private String created;

  @UpdateTimestamp
  private String updated;

  public Employee() {
  }

  public Employee(Long employeeId, String employeeName, String email, String phoneNumber) {
    this.employeeId = employeeId;
    this.employeeName = employeeName;
    this.email = email;
    this.phoneNumber = phoneNumber;
  }

  public Long getEmployeeId() {
    return employeeId;
  }

  public void setEmployeeId(Long employeeId) {
    this.employeeId = employeeId;
  }

  public String getEmployeeName() {
    return employeeName;
  }

  public void setEmployeeName(String employeeName) {
    this.employeeName = employeeName;
  }

  public String getEmail() {
    return email;
  }

  public void setEmail(String email) {
    this.email = email;
  }

  public String getPhoneNumber() {
    return phoneNumber;
  }

  public void setPhoneNumber(String phoneNumber) {
    this.phoneNumber = phoneNumber;
  }

  public String getCreated() {
    return created;
  }

  public void setCreated(String created) {
    this.created = created;
  }

  public String getUpdated() {
    return updated;
  }

  public void setUpdated(String updated) {
    this.updated = updated;
  }
}
