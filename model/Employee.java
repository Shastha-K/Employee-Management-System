public class Employee {
    private String name;
    private int id;
    private String email;
    private double salary;
    private String dept;

    public Employee(){}

    public Employee(String name, int id, String email, int salary, String dept) {
        this.name = name;
        this.id = id;
        this.email = email;
        this.salary = salary;
        this.dept = dept;
    }
//get/find
    public int getId() {
        return id;
    }

    public int getSalary() {
        return salary;
    }

    public String getDept() {
        return dept;
    }

    public String getEmail() {
        return email;
    }

    public String getName() {
        return name;
    }
//set
    public void setDept(String dept) {
        this.dept = dept;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setSalary(int salary) {
        this.salary = salary;
    }

    public void displayDetails(){
        System.out.println("Employee Details:");
        System.out.println("Name: " + name);
        System.out.println("ID: " + id);
        System.out.println("Email: " + email);
        System.out.println("Salary: " + salary);
        System.out.println("Department: " + dept);
    }

}