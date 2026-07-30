package com.employee.service;

import com.employee.exception.DuplicateEmployeeException;
import com.employee.exception.EmployeeNotFoundException;
import com.employee.exception.InvalidSalaryException;
import com.employee.model.Employee;
import java.util.*;

public interface EmployeeService {

    String add(Employee employee) throws DuplicateEmployeeException, InvalidSalaryException;

    void remove(int employeeId) throws EmployeeNotFoundException;

    Employee search(int employeeId) throws EmployeeNotFoundException;

    List<Employee> search(String employeeName) throws EmployeeNotFoundException;

    void viewEmployees();

    void displayDepartmentWise();

    void sortEmployeesBySalary();

}
