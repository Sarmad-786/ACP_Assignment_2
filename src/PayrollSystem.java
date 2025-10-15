import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class PayrollSystem {
    private List<Employee> employees = new ArrayList<>();
    private final int MAX_EMPLOYEES = 5;
    private Scanner input = new Scanner(System.in);

    public static void main(String[] args) {
        new PayrollSystem().menu();
    }

    private void menu() {
        int choice;
        do {
            System.out.println("\n==== Employee Payroll System ====");
            System.out.println("1. Add Employee");
            System.out.println("2. View All Employees");
            System.out.println("3. Search Employee");
            System.out.println("4. Highest Salary");
            System.out.println("5. Average Salary");
            System.out.println("6. Generate Payslip");
            System.out.println("7. Exit");
            System.out.print("Enter choice: ");
            choice = input.nextInt();
            input.nextLine(); // clear buffer

            switch (choice) {
                case 1 -> addEmployee();
                case 2 -> viewEmployees();
                case 3 -> searchEmployee();
                case 4 -> showHighestSalary();
                case 5 -> showAverageSalary();
                case 6 -> generatePayslip();
                case 7 -> System.out.println("Exiting... Thank you!");
                default -> System.out.println("Invalid choice. Try again.");
            }
        } while (choice != 7);
    }

    private void addEmployee() {
        if (employees.size() >= MAX_EMPLOYEES) {
            System.out.println("Cannot add more than " + MAX_EMPLOYEES + " employees.");
            return;
        }

        System.out.print("Enter Employee Type (Permanent/Contract): ");
        String type = input.nextLine().trim();

        System.out.print("Enter Employee ID: ");
        String id = input.nextLine().trim();

        System.out.print("Enter Name: ");
        String name = input.nextLine().trim();

        System.out.print("Enter Basic Salary: ");
        double salary = input.nextDouble();
        input.nextLine();

        Employee emp;
        if (type.equalsIgnoreCase("Permanent")) {
            System.out.print("Enter Bonus: ");
            double bonus = input.nextDouble();
            emp = new PermanentEmployee(id, name, salary, bonus);
        } else {
            System.out.print("Enter Contract Duration (months): ");
            int months = input.nextInt();
            emp = new ContractEmployee(id, name, salary, months);
        }
        employees.add(emp);
        System.out.println("Employee added successfully!");
    }

    private void viewEmployees() {
        if (employees.isEmpty()) {
            System.out.println("No employees found.");
            return;
        }

        System.out.println("\n--- Employee List ---");
        for (Employee e : employees) {
            System.out.println(e);
        }
    }

    private void searchEmployee() {
        System.out.print("Enter Employee ID to search: ");
        String id = input.nextLine();

        for (Employee e : employees) {
            if (e.getEmpId().equalsIgnoreCase(id)) {
                System.out.println("Employee Found!");
                ((Payable) e).generatePayslip();
                return;
            }
        }
        System.out.println("Employee not found!");
    }

    private void showHighestSalary() {
        if (employees.isEmpty()) {
            System.out.println("No employees found.");
            return;
        }

        Employee highest = employees.get(0);
        double maxSalary = ((Payable) highest).calculateNetSalary();

        for (Employee e : employees) {
            double net = ((Payable) e).calculateNetSalary();
            if (net > maxSalary) {
                maxSalary = net;
                highest = e;
            }
        }

        System.out.println("\n--- Highest Paid Employee ---");
        System.out.println("ID: " + highest.getEmpId());
        System.out.println("Name: " + highest.getName());
        System.out.println("Net Salary: " + maxSalary);
    }

    private void showAverageSalary() {
        if (employees.isEmpty()) {
            System.out.println("No employees found.");
            return;
        }

        double total = 0;
        for (Employee e : employees) {
            total += ((Payable) e).calculateNetSalary();
        }
        double avg = total / employees.size();
        System.out.println("Average Net Salary: " + avg);
    }

    private void generatePayslip() {
        System.out.print("Enter Employee ID to generate payslip: ");
        String id = input.nextLine();

        for (Employee e : employees) {
            if (e.getEmpId().equalsIgnoreCase(id)) {
                ((Payable) e).generatePayslip();
                return;
            }
        }
        System.out.println("Employee not found!");
    }
}
