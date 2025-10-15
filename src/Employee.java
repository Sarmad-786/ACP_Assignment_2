/**
 * Abstract Class Employee: Serves as the base class for all employee types,
 * implementing Inheritance and defining common properties (Encapsulation).
 */
public abstract class Employee {
    // Data members are private to enforce Encapsulation
    private String empId;
    private String name;
    private double basicSalary;

    // Constant for consistent payslip formatting
    protected static final String SEPARATOR = "-----------------------------------------";

    /**
     * Constructor to initialize common employee data.
     */
    public Employee(String empId, String name, double basicSalary) {
        this.empId = empId;
        this.name = name;
        this.basicSalary = basicSalary;
    }

    /**
     * Abstract method: Tax calculation logic is deferred to subclasses (Polymorphism).
     * @return The calculated tax amount.
     */
    public abstract double calculateTax();

    // --- Getters (For Encapsulation) ---
    public String getEmpId() {
        return empId;
    }

    public String getName() {
        return name;
    }

    public double getBasicSalary() {
        return basicSalary;
    }
    
    // --- Setter ---
    public void setBasicSalary(double basicSalary) {
        // Basic validation for data integrity
        if (basicSalary > 0) {
            this.basicSalary = basicSalary;
        } else {
            System.out.println("Error: Basic salary must be a positive value.");
        }
    }
}
