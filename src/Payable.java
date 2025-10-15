/**
 * Payable Interface: Defines the contract for any object (Employee)
 * that is eligible to be paid. This enforces Abstraction.
 */
public interface Payable {
    /**
     * Calculates the net salary after applying all necessary deductions.
     * @return The employee's net salary.
     */
    double calculateNetSalary();

    /**
     * Prints a detailed payslip summary to the console.
     */
    void generatePayslip();
}
