package com.employee.service;

import com.employee.exception.DuplicateEmployeeException;
import com.employee.exception.EmployeeNotFoundException;
import com.employee.exception.InvalidSalaryException;
import com.employee.model.Employee;
import java.util.*;

public interface EmployeeService {

    void addEmployee(Employee employee) throws DuplicateEmployeeException, InvalidSalaryException;

    void removeEmployee(int employeeId) throws EmployeeNotFoundException;

    Employee searchEmployee(int employeeId) throws EmployeeNotFoundException;

    List<Employee> searchEmployee(String employeeName) throws EmployeeNotFoundException;

    void viewEmployees();

    void displayDepartmentWise();

    void sortEmployeesBySalary();

}
