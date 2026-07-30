package com.employee.service;

import com.employee.exception.DuplicateEmployeeException;
import com.employee.exception.EmployeeNotFoundException;
import com.employee.exception.InvalidSalaryException;
import com.employee.model.Employee;
import com.employee.util.EmployeeComparator;
import java.util.*;

public class EmployeeServiceImpl implements EmployeeService {

    private final List<Employee> employeeList;
    private final Map<Integer, Employee> employeeMap;

    public EmployeeServiceImpl() {
        employeeList = new ArrayList<>();
        employeeMap = new HashMap<>();
    }

    @Override
    public String add(Employee employee) throws DuplicateEmployeeException, InvalidSalaryException {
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
        return employee.toString();
    }

    @Override
    public void remove(int employeeId) throws EmployeeNotFoundException {
        Employee employee = employeeMap.get(employeeId);
        if (employee == null) {
            throw new EmployeeNotFoundException("Employee does not exist.");
        }
        employeeList.remove(employee);
        employeeMap.remove(employeeId);
    }

    @Override
    public Employee search(int employeeId) throws EmployeeNotFoundException {
        Employee employee = employeeMap.get(employeeId);
        if (employee == null) {
            throw new EmployeeNotFoundException("Employee ID not found.");
        }
        return employee;
    }

    @Override
    public List<Employee> search(String employeeName) throws EmployeeNotFoundException {
        List<Employee> search = new ArrayList<>();
        String q = employeeName == null ? "": employeeName.toLowerCase();
        for(Employee employee: employeeList){
            if(employee.getName() != null && employee.getName().toLowerCase().contains(q)){
                search.add(employee);
            }
        }
        if(search.isEmpty()) throw new EmployeeNotFoundException("Employee not found.");
        return search;
//        for (Employee employee : employeeList) {
//            if (employee.getName().equalsIgnoreCase(employeeName)) {
//                return employee;
//            }
//        }
//        throw new EmployeeNotFoundException("Employee not found.");
    }


    @Override
    public void viewEmployees() {
        if (employeeList.isEmpty()) {
            System.out.println("No employees available.");
            return;
        }
        for (Employee employee : employeeList) {
            System.out.println(employee);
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
            System.out.println(employee);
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
            int i = 1;
            for (Employee employee : entry.getValue()) {
                System.out.println(i + ". " + employee);
                i++;
            }
            System.out.println();
        }
    }
}
