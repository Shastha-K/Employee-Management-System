package com.employee.service;

import com.employee.exception.DuplicateEmployeeException;
import com.employee.exception.EmployeeNotFoundException;
import com.employee.exception.InvalidSalaryException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import com.employee.model.Employee;
import com.employee.util.EmployeeComparator;

public class EmployeeServiceImpl implements EmployeeService {

    private final List<Employee> employeeList;
    private final Map<Integer, Employee> employeeMap;

    public EmployeeServiceImpl() {
        employeeList = new ArrayList<>();
        employeeMap = new HashMap<>();
    }

    @Override
    public void addEmployee(Employee employee) throws DuplicateEmployeeException, InvalidSalaryException {
        if (employeeMap.containsKey(employee.getEmployeeId())) {
            throw new DuplicateEmployeeException("Employee ID " + employee.getEmployeeId() + " already exists.");
        }
        if (employee.getAge() <= 18) {
            throw new IllegalArgumentException("Employee must be older than 18 years of age.");
        }
        if (employee.getSalary() <= 0) {
            throw new InvalidSalaryException("Salary must be greater than zero.");
        }
        if (!employee.getEmail().contains("@")) {
            throw new IllegalArgumentException("Invalid email!");
        }

        employeeList.add(employee);
        employeeMap.put(employee.getEmployeeId(), employee);
    }

    @Override
    public void removeEmployee(int employeeId) throws EmployeeNotFoundException {
        Employee employee = employeeMap.get(employeeId);
        if (employee == null) {
            throw new EmployeeNotFoundException("Employee does not exist.");
        }
        employeeList.remove(employee);
        employeeMap.remove(employeeId);
    }

    @Override
    public Employee searchEmployee(int employeeId) throws EmployeeNotFoundException {
        Employee employee = employeeMap.get(employeeId);
        if (employee == null) {
            throw new EmployeeNotFoundException("Employee ID not found.");
        }
        return employee;
    }

    @Override
    public Employee searchEmployee(String employeeName) throws EmployeeNotFoundException {
        for (Employee employee : employeeList) {
            if (employee.getName().equalsIgnoreCase(employeeName)) {
                return employee;
            }
        }
        throw new EmployeeNotFoundException("Employee not found.");
    }

    @Override
    public void updateSalary(int employeeId, double salary) throws EmployeeNotFoundException, InvalidSalaryException {
        if (salary <= 0) {
            throw new InvalidSalaryException("Salary must be greater than zero.");
        }
        Employee employee = searchEmployee(employeeId);
        employee.setSalary(salary);
        System.out.println("Salary updated successfully.");
    }

    @Override
    public void updateSalary(String employeeName, double salary) throws EmployeeNotFoundException, InvalidSalaryException {
        if (salary <= 0) {
            throw new InvalidSalaryException("Salary must be greater than zero.");
        }
        Employee employee = searchEmployee(employeeName);
        employee.setSalary(salary);
        System.out.println("Salary updated successfully.");
    }

    @Override
    public void viewEmployees() {
        if (employeeList.isEmpty()) {
            System.out.println("No employees available.");
            return;
        }
        for (Employee employee : employeeList) {
            employee.displayDetails();
        }
    }

    @Override
    public void sortEmployeesBySalary() {
        if (employeeList.isEmpty()) {
            System.out.println("No employees available.");
            return;
        }
        Collections.sort(employeeList, new EmployeeComparator());
        System.out.println("Employees Sorted by Salary:");
        for (Employee employee : employeeList) {
            employee.displayDetails();
        }
    }

    @Override
    public void displayDepartmentWise() {
        if (employeeList.isEmpty()) {
            System.out.println("No employees available.");
            return;
        }
        Map<String, List<Employee>> departmentMap = new HashMap<>();
        for (Employee employee : employeeList) {
            departmentMap.computeIfAbsent(employee.getDepartment(), key -> new ArrayList<>()).add(employee);
        }

        for (Map.Entry<String, List<Employee>> entry : departmentMap.entrySet()) {
            System.out.println("Department: " + entry.getKey());
            for (Employee employee : entry.getValue()) {
                employee.displayDetails();
            }
        }
    }
}
