package com.employee.model;
import java.time.LocalDate;
public class Employee {
    private int employeeId;
    private String name;
    private int age;
    private String department;
    private double salary;
    private String email;
    private Role role;
    private EmployeeType employeeType;
    private LocalDate startDate;
    private LocalDate endDate;

    public Employee(){}

    public Employee(int employeeId, String name, int age, String department, double salary, String email, Role role, EmployeeType employeeType, LocalDate startDate, LocalDate endDate) {
        this.employeeId = employeeId;
        this.name = name;
        this.age = age;
        this.department = department;
        this.salary = salary;
        this.email = email;
        this.role = role;
        this.employeeType = employeeType;
        this.startDate = startDate;
        this.endDate = endDate;
    }
//get/find
    public int getEmployeeId() {
        return employeeId;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public String getDepartment() {
        return department;
    }

    public double getSalary() {
        return salary;
    }

    public String getEmail() {
        return email;
    }

    public Role getRole() {
        return role;
    }

    public EmployeeType getEmployeeType() {
        return employeeType;
    }

    public LocalDate getStartDate() {
        return startDate;
    }

    public LocalDate getEndDate() {
        return endDate;
    }

//set
    public void setEmployeeId(int employeeId) {
        this.employeeId = employeeId;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    public void setRole(Role role) {
        this.role = role;
    }

    public void setEmployeeType(EmployeeType employeeType) {
        this.employeeType = employeeType;
    }

    public void setStartDate(LocalDate startDate) {
        this.startDate = startDate;
    }

    public void setEndDate(LocalDate endDate) {
        this.endDate = endDate;
    }

    @Override
    public String toString() {
        return "Employee{" +
               "employeeId=" + employeeId +
               ", name='" + name + '\'' +
               ", age=" + age +
               ", department='" + department + '\'' +
               ", role=" + role +
               ", type=" + employeeType +
               (startDate != null ? ", startDate=" + startDate : "") +
               (endDate != null ? ", endDate=" + endDate : "") +
               ", email='" + email + '\'' +
               ", salary=" + salary +
               '}';
    }

}