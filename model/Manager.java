package model;

public class Manager extends Employee {
    private int teamSize;

    public Manager() {
        super();
    }

    public Manager(int employeeId, String name, int age, String department, double salary, String email, int teamSize) {
        super(employeeId, name, age, department, salary, email);
        this.teamSize = teamSize;
    }

    public int getTeamSize() {
        return teamSize;
    }

    public void setTeamSize(int teamSize) {
        this.teamSize = teamSize;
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
        System.out.println("Team Size: " + teamSize);
    }
}