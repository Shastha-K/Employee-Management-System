public class Developer extends Employee {
    public Developer() {
        super();
    }

    public Developer(int employeeId, String name, int age,
                     String department, double salary, String email) {

        super(employeeId, name, age, department, salary, email);
    }


    // Overridden Method
    @Override
    public void displayDetails() {
        System.out.println("Developer Details:");
        System.out.println("Employee ID: " + getEmployeeId());
        System.out.println("Name: " + getName());
        System.out.println("Age: " + getAge());
        System.out.println("Department: " + getDepartment());
        System.out.println("Salary: " + getSalary());
        System.out.println("Email: " + getEmail());
    }
}