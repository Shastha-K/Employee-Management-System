package com.employee.model;
public class Employee {
    private int employeeId;
    private String name;
    private int age;
    private String department;
    private double salary;
    private String email;
    private Role role;
    private EmployeeType employeeType;
    private String startDate;
    private String endDate;

    public Employee(){}

    public Employee(int employeeId, String name, int age, String department, double salary, String email, Role role, EmployeeType employeeType, String startDate, String endDate) {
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

    public String getStartDate() {
        return startDate;
    }

    public String getEndDate() {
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

    public void setStartDate(String startDate) {
        this.startDate = startDate;
    }

    public void setEndDate(String endDate) {
        this.endDate = endDate;
    }

    public void displayDetails(){
        System.out.println("Employee Details:");
        System.out.println("Employee ID: " + employeeId);
        System.out.println("Name: " + name);
        System.out.println("Role: " + role);
        System.out.println("Type: " + employeeType);
        if (startDate != null && !startDate.isEmpty()) {
            System.out.println("Start Date: " + startDate);
        }
        if (endDate != null && !endDate.isEmpty()) {
            System.out.println("End Date: " + endDate);
        }
        System.out.println("Age: " + age);
        System.out.println("Department: " + department);
        System.out.println("Email: " + email);
        System.out.println("Salary: " + salary);
    }

}