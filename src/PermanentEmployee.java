/**
 * Inherits from Employee and implements the Payable interface.
 */
public class PermanentEmployee extends Employee implements Payable {
    private double bonus;
    private static final double TAX_RATE = 0.10; // 10% tax rate

    public PermanentEmployee(String empId, String name, double basicSalary, double bonus) {
        super(empId, name, basicSalary);
        this.bonus = bonus;
    }

    // Getter for bonus
    public double getBonus() {
        return bonus;
    }

    /**
     * Implementation of the abstract method from Employee.
     * Tax is 10% of (basicSalary + bonus).
     */
    @Override
    public double calculateTax() {
        return (getBasicSalary() + bonus) * TAX_RATE;
    }

    /**
     * Implementation of the interface method from Payable.
     * Net Salary = (Basic Salary + Bonus) - Tax.
     */
    @Override
    public double calculateNetSalary() {
        return (getBasicSalary() + bonus) - calculateTax();
    }

    /**
     * Displays a formatted payslip breakdown.
     */
    @Override
    public void generatePayslip() {
        System.out.println(SEPARATOR);
        System.out.printf("| Payslip for Permanent Employee (ID: %s) |\n", getEmpId());
        System.out.println(SEPARATOR);
        System.out.printf("| Name: %-34s |\n", getName());
        System.out.printf("| Basic Salary: %-25.2f |\n", getBasicSalary());
        System.out.printf("| Bonus: %-31.2f |\n", bonus);
        System.out.println(SEPARATOR);
        System.out.printf("| Gross Income: %-26.2f |\n", (getBasicSalary() + bonus));
        System.out.printf("| Tax Deduction (10%%): %-19.2f |\n", calculateTax());
        System.out.println(SEPARATOR);
        System.out.printf("| **NET SALARY**: %-26.2f |\n", calculateNetSalary());
        System.out.println(SEPARATOR);
    }
}
