
import java.util.*;
import com.employee.exception.DuplicateEmployeeException;
import com.employee.exception.EmployeeNotFoundException;
import com.employee.exception.InvalidSalaryException;
import com.employee.model.Employee;
import com.employee.model.EmployeeType;
import com.employee.model.Role;
import com.employee.service.EmployeeService;
import com.employee.service.EmployeeServiceImpl;

public class Main {

    public static void main(String[] args) {
        EmployeeService service = new EmployeeServiceImpl();
        Scanner sc = new Scanner(System.in);
        int choice = 0;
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

            try {
                choice = sc.nextInt();
                sc.nextLine();

                switch (choice) {
                    case 1:
                        System.out.println("Select Employee Role:");
                        Role[] roles = Role.values();
                        for (int i = 0; i < roles.length; i++) {
                            System.out.println((i + 1) + ". " + roles[i]);
                        }
                        System.out.print("Enter choice: ");
                        int roleChoice = sc.nextInt();
                        sc.nextLine();
                        if (roleChoice < 1 || roleChoice > roles.length) {
                            throw new IllegalArgumentException("Invalid role choice.");
                        }
                        Role role = roles[roleChoice - 1];

                        System.out.println("Select Employee Type:");
                        EmployeeType[] types = EmployeeType.values();
                        for (int i = 0; i < types.length; i++) {
                            System.out.println((i + 1) + ". " + types[i]);
                        }
                        System.out.print("Enter choice: ");
                        int typeChoice = sc.nextInt();
                        sc.nextLine();
                        if (typeChoice < 1 || typeChoice > types.length) {
                            throw new IllegalArgumentException("Invalid type choice.");
                        }
                        EmployeeType type = types[typeChoice - 1];

                        String startDate = "";
                        String endDate = "";
                        if (type == EmployeeType.CONTRACT || type == EmployeeType.INTERN) {
                            System.out.print("Enter Start Date: ");
                            startDate = sc.nextLine();
                            System.out.print("Enter End Date: ");
                            endDate = sc.nextLine();
                        }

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

                        Employee emp = new Employee(id, name, age, department, salary, email, role, type, startDate, endDate);
                        service.addEmployee(emp);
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
                        } else {
                            System.out.println("Invalid Choice.");
                        }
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
                        } else {
                            System.out.println("Invalid Choice.");
                        }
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
                        break;

                    default:
                        System.out.println("Invalid Choice.");
                }
            } catch (InputMismatchException e) {
                System.out.println("Invalid input type. Please enter the correct format.");
                sc.nextLine(); // clear buffer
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
            }
        } while (choice != 8);
        System.out.println("The End.");
        sc.close();
    }
}
