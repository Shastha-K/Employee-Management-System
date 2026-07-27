package service;

import exception.DuplicateEmployeeException;
import exception.EmployeeNotFoundException;
import exception.InvalidSalaryException;
import model.Employee;

public interface EmployeeService{
    void addEmployee(Employee employee) throws DuplicateEmployeeException, InvalidSalaryException;

    void removeEmployee(int employeeId) throws EmployeeNotFoundException;

    Employee searchEmployee(int employeeId) throws EmployeeNotFoundException;

    Employee searchEmployee(String employeeName) throws EmployeeNotFoundException;

    void updateSalary(String employeeName, double salary) throws EmployeeNotFoundException, InvalidSalaryException;

    void updateSalary(int employeeId, double salary) throws EmployeeNotFoundException, InvalidSalaryException;

    void viewEmployees();
    void displayDepartmentWise();
    void sortEmployeesBySalary();

}