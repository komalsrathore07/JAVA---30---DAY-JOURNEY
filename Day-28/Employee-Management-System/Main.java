import java.util.ArrayList;
import java.util.Scanner;

class Employee {

    private int id;
    private String name;
    private double salary;

    public Employee(int id, String name, double salary) {
        this.id = id;
        this.name = name;
        this.salary = salary;
    }

    public int getId() {
        return id;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    public void display() {
        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Salary: " + salary);
        System.out.println("----------------------");
    }
}

class EmployeeManager {

    private ArrayList<Employee> employees = new ArrayList<>();

    public void addEmployee(Employee employee) {

        for (Employee e : employees) {
            if (e.getId() == employee.getId()) {
                System.out.println("Employee ID already exists!");
                return;
            }
        }

        employees.add(employee);
        System.out.println("Employee added successfully!");
    }

    public void showEmployees() {

        if (employees.isEmpty()) {
            System.out.println("No employees found!");
            return;
        }

        for (Employee e : employees) {
            e.display();
        }
    }

    public void searchEmployee(int id) {

        for (Employee e : employees) {
            if (e.getId() == id) {
                e.display();
                return;
            }
        }

        System.out.println("Employee not found!");
    }

    public void updateSalary(int id, double salary) {

        if (salary <= 0) {
            System.out.println("Invalid salary!");
            return;
        }

        for (Employee e : employees) {
            if (e.getId() == id) {
                e.setSalary(salary);
                System.out.println("Salary updated!");
                return;
            }
        }

        System.out.println("Employee not found!");
    }

    public void removeEmployee(int id) {

        for (int i = 0; i < employees.size(); i++) {
            if (employees.get(i).getId() == id) {
                employees.remove(i);
                System.out.println("Employee removed!");
                return;
            }
        }

        System.out.println("Employee not found!");
    }

    public void totalSalary() {

        double total = 0;

        for (Employee e : employees) {
            total += e.getSalary();
        }

        System.out.println("Total Salary Expenditure: " + total);
    }
}

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        EmployeeManager manager = new EmployeeManager();

        int choice = -1;

        while (choice != 0) {

            try {

                System.out.println("\n===== EMPLOYEE MANAGEMENT SYSTEM =====");
                System.out.println("1. Add Employee");
                System.out.println("2. Show Employees");
                System.out.println("3. Search Employee");
                System.out.println("4. Update Salary");
                System.out.println("5. Remove Employee");
                System.out.println("6. Total Salary Expenditure");
                System.out.println("0. Exit");

                System.out.print("Enter choice: ");
                choice = sc.nextInt();

                switch (choice) {

                    case 1:

                        System.out.print("Enter ID: ");
                        int id = sc.nextInt();

                        sc.nextLine();

                        System.out.print("Enter Name: ");
                        String name = sc.nextLine();

                        System.out.print("Enter Salary: ");
                        double salary = sc.nextDouble();

                        if (salary <= 0) {
                            System.out.println("Invalid salary!");
                            break;
                        }

                        manager.addEmployee(
                            new Employee(id, name, salary)
                        );

                        break;

                    case 2:
                        manager.showEmployees();
                        break;

                    case 3:
                        System.out.print("Enter Employee ID: ");
                        manager.searchEmployee(sc.nextInt());
                        break;

                    case 4:
                        System.out.print("Enter Employee ID: ");
                        int updateId = sc.nextInt();

                        System.out.print("Enter New Salary: ");
                        double newSalary = sc.nextDouble();

                        manager.updateSalary(updateId, newSalary);
                        break;

                    case 5:
                        System.out.print("Enter Employee ID: ");
                        manager.removeEmployee(sc.nextInt());
                        break;

                    case 6:
                        manager.totalSalary();
                        break;

                    case 0:
                        System.out.println("Thank you!");
                        break;

                    default:
                        System.out.println("Invalid choice!");
                }

            } catch (Exception e) {

                System.out.println("Invalid input!");
                sc.nextLine();
            }
        }

        sc.close();
    }
}
