import java.util.*;
import model.Developer;
import model.Employee;
import model.Manager;
import service.EmployeeService;
import service.EmployeeServiceImpl;
import exception.DuplicateEmployeeException;
import exception.EmployeeNotFoundException;
import exception.InvalidSalaryException;

public class Main {
    public static void main(String[] args) {
        EmployeeService service = new EmployeeServiceImpl();
        Scanner sc = new Scanner(System.in);
        int choice;
        do {
            System.out.println("EMPLOYEE MANAGEMENT SYSTEM");
            System.out.println("1. Add Employee");
            System.out.println("2. View Employees");
            System.out.println("3. Search Employee");
            System.out.println("4. Update Salary");
            System.out.println("5. Delete Employee");
            System.out.println("6. Sort Employee by salary");
            System.out.println("7. Department-wise Sort");
            System.out.println("8. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            try {
                switch (choice) {
                    case 1:
                        System.out.println("1. Developer");
                        System.out.println("2. Manager");
                        System.out.print("Choose Employee Type: ");

                        int type = sc.nextInt();
                        sc.nextLine();

                        System.out.print("Enter Employee ID: ");
                        int id = sc.nextInt();
                        sc.nextLine();

                        System.out.print("Enter Name: ");
                        String name = sc.nextLine();

                        System.out.print("Enter Age: ");
                        int age = sc.nextInt();
                        sc.nextLine();

                        System.out.print("Enter Department: ");
                        String department = sc.nextLine();

                        System.out.print("Enter Salary: ");
                        double salary = sc.nextDouble();
                        sc.nextLine();

                        System.out.print("Enter Email: ");
                        String email = sc.nextLine();

                        if (type == 1) {
                            System.out.print("Enter Programming Language: ");
                            String language = sc.nextLine();
                            Developer developer = new Developer(id, name, age, department, salary, email, language);
                            service.addEmployee(developer);
                        } else if (type == 2) {
                            System.out.print("Enter Team Size: ");
                            int teamSize = sc.nextInt();
                            sc.nextLine();
                            Manager manager = new Manager(id, name, age, department, salary, email, teamSize);
                            service.addEmployee(manager);
                        } else System.out.println("Invalid Employee Type.");
                        break;

                    case 2:
                        service.viewEmployees();
                        break;

                    case 3:
                        System.out.println("Search By:");
                        System.out.println("1. Employee ID");
                        System.out.println("2. Employee Name");
                        int searchChoice = sc.nextInt();
                        sc.nextLine();
                        if (searchChoice == 1) {
                            System.out.print("Enter Employee ID: ");
                            int searchId = sc.nextInt();
                            sc.nextLine();
                            Employee employee = service.searchEmployee(searchId);
                            employee.displayDetails();
                        } else if (searchChoice == 2) {
                            System.out.print("Enter Employee Name: ");
                            String searchName = sc.nextLine();
                            Employee employee = service.searchEmployee(searchName);
                            employee.displayDetails();
                        } else System.out.println("Invalid Choice.");
                        break;

                    case 4:
                        System.out.println("Update Salary By:");
                        System.out.println("1. Employee ID");
                        System.out.println("2. Employee Name");
                        int updateChoice = sc.nextInt();
                        sc.nextLine();
                        if (updateChoice == 1) {
                            System.out.print("Enter Employee ID: ");
                            int employeeId = sc.nextInt();
                            System.out.print("Enter New Salary: ");
                            double newSalary = sc.nextDouble();
                            sc.nextLine();
                            service.updateSalary(employeeId, newSalary);
                        } else if (updateChoice == 2) {
                            System.out.print("Enter Employee Name: ");
                            String employeeName = sc.nextLine();
                            System.out.print("Enter New Salary: ");
                            double newSalary = sc.nextDouble();
                            sc.nextLine();
                            service.updateSalary(employeeName, newSalary);
                        } else System.out.println("Invalid Choice.");
                        break;

                    case 5:
                        System.out.print("Enter Employee ID to Delete: ");
                        int deleteId = sc.nextInt();
                        sc.nextLine();
                        service.removeEmployee(deleteId);
                        break;

                    case 6:
                        service.sortEmployeesBySalary();
                        break;

                    case 7:
                        service.displayDepartmentWise();
                        break;

                    case 8:
                        System.out.println("The End.");
                        break;

                    default:
                        System.out.println("Invalid Choice.");
                }
            } catch (DuplicateEmployeeException e) {

                System.out.println("Error: " + e.getMessage());

            } catch (EmployeeNotFoundException e) {

                System.out.println("Error: " + e.getMessage());

            } catch (InvalidSalaryException e) {

                System.out.println("Error: " + e.getMessage());

            } catch (IllegalArgumentException e) {

                System.out.println("Validation Error: " + e.getMessage());

            } catch (Exception e) {

                System.out.println("Unexpected Error: " + e.getMessage());

            } finally {

                System.out.println("The End");

            }
        }
            while (choice != 8) ;
            sc.close();
    }
}
