class Employee {
    private int id;
    private String name;
    private double salary;

    public Employee(int id, String name, double salary) {
        this.id = id;
        this.name = name;
        this.salary = salary;
    }

    public void raiseSalary(double percent) {
        System.out.println(name + "'s salary raised by " + percent + "%.");
        salary += salary * percent / 100;
        System.out.println("New Salary: " + salary);
    }

    public void display() {
        System.out.println("ID: " + id + ", Name: " + name + ", Salary: " + salary);
    }
}

public class EmployeeDemo {
    public static void main(String[] args) {
        Employee developer_abhishek = new Employee(1001, "developer_abhishek", 60000);
        developer_abhishek.display();

        developer_abhishek.raiseSalary(10.0);
    }
}