/**
 * ContractEmployee: Represents an employee on a fixed-duration contract.
 * Inherits from Employee and implements the Payable interface.
 */
public class ContractEmployee extends Employee implements Payable {
    private int contractDuration; // Duration in months
    private static final double TAX_RATE = 0.05; // 5% tax rate

    public ContractEmployee(String empId, String name, double basicSalary, int contractDuration) {
        super(empId, name, basicSalary);
        this.contractDuration = contractDuration;
    }

    // Getter for contractDuration
    public int getContractDuration() {
        return contractDuration;
    }

    /**
     * Implementation of the abstract method from Employee.
     * Tax is 5% of basicSalary.
     */
    @Override
    public double calculateTax() {
        return getBasicSalary() * TAX_RATE;
    }

    /**
     * Implementation of the interface method from Payable.
     * Net Salary = Basic Salary - Tax.
     */
    @Override
    public double calculateNetSalary() {
        return getBasicSalary() - calculateTax();
    }

    /**
     * Displays a formatted payslip breakdown, including contract duration.
     */
    @Override
    public void generatePayslip() {
    System.out.println("===========================================");
    System.out.println("Payslip for Contract Employee (ID: " + getEmpId() + ")");
    System.out.println("===========================================");
    System.out.println("Name: " + getName());
    System.out.println("Contract Duration: " + contractDuration + " months");
    System.out.println("Basic Salary: " + getBasicSalary());
    System.out.println("Tax Deduction (5%): " + calculateTax());
    System.out.println("-------------------------------------------");
    System.out.println("NET SALARY: " + calculateNetSalary());
    System.out.println("=======================================----");
}

    }

