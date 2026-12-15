import java.util.*;
class Employees {
    private String name;
    private int id;
    private double salary;
    static int count = 0;
    Employees(int ID, String Name, double Salary) {
        this.id = ID;
        this.name = Name;
        this.salary = Salary;
        count++;
    }
    double calculateHRA() {
        return salary * 0.20;
    }
    double calculateDA() {
        return salary * 0.10;
    }
    double calculateTotalSalary() {
        return salary + calculateHRA() + calculateDA();
    }
    void displayDetails() {
        System.out.println("--------------------------");
        System.out.println("Employee ID: " + id);
        System.out.println("Employee Name: " + name);
        System.out.println("Basic Salary: " + salary);
        System.out.println("HRA: " + calculateHRA());
        System.out.println("DA: " + calculateDA());
        System.out.println("Total Salary: " + calculateTotalSalary());
    }
}
public class PayRollManagmentSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter number of employees:");
        int n = sc.nextInt();
        sc.nextLine();
        Employees[] emp = new Employees[n];
        for(int i = 0; i < n; i++) {
            System.out.println("\nEmployee " + (i + 1));
            System.out.println("Enter employee name:");
            String name = sc.nextLine();
            System.out.println("Enter employee ID:");
            int id = sc.nextInt();
            System.out.println("Enter basic salary:");
            double salary = sc.nextDouble();
            sc.nextLine();
            emp[i] = new Employees(id, name, salary);
        }
        System.out.println("\n===== EMPLOYEE PAYROLL =====");
        for(int i = 0; i < n; i++) {
            emp[i].displayDetails();
        }
        System.out.println("--------------------------");
        System.out.println("Total employees: " + Employees.count);
        sc.close();
    }
}