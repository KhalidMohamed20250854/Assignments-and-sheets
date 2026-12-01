import java.util.Scanner;

class Employee {
    private String employeeName;
    private int employeeID;
    private double salary;

    public Employee() {
        this.employeeName = "";
        this.employeeID = 0;
        this.salary = 0.0;
    }

    public Employee(String employeeName, int employeeID, double salary) {
        this.employeeName = employeeName;
        this.employeeID = employeeID;
        this.salary = salary;
    }

    public String getEmployeeName() {
        return employeeName;
    }

    public void setEmployeeName(String employeeName) {
        this.employeeName = employeeName;
    }

    public int getEmployeeID() {
        return employeeID;
    }

    public void setEmployeeID(int employeeID) {
        this.employeeID = employeeID;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    public void increaseSalary(double percentage) {
        salary += salary * (percentage / 100.0);
    }

    public boolean isHighSalary() {
        return salary > 10000;
    }
}

public class Problem2 {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.print("Enter number of employees: ");
        int n = s.nextInt();

        Employee[] employees = new Employee[n];
        for (int i = 0; i < n; i++) {
            System.out.print("Enter name, ID, and salary: ");
            String name = s.next();
            int id = s.nextInt();
            double salary = s.nextDouble();
            employees[i] = new Employee(name, id, salary);
        }

        if (n > 0) {
            System.out.print("Enter percentage to increase salary of employee 1: ");
            double pct = s.nextDouble();
            employees[0].increaseSalary(pct);
        }

        for (int i = 0; i < n; i++) {
            System.out.println("Name: " + employees[i].getEmployeeName() +
                    ", ID: " + employees[i].getEmployeeID() +
                    ", Salary: " + employees[i].getSalary() +
                    ", High Salary (>10000): " + employees[i].isHighSalary());
        }
    }
}
