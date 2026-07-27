public class Manager extends Employee {
    public Manager() {
        super();
    }

    public Manager(int employeeId, String name, int age, String department, double salary, String email) {
        super(employeeId, name, age, department, salary, email);
    }


    // Overridden Method
    @Override
    public void displayDetails() {
        System.out.println("Manager Details:");
        System.out.println("Employee ID: " + getEmployeeId());
        System.out.println("Name: " + getName());
        System.out.println("Age: " + getAge());
        System.out.println("Department: " + getDepartment());
        System.out.println("Salary: " + getSalary());
        System.out.println("Email: " + getEmail());
    }
}