public class CommissionEmployee extends Employee {
    private double baseSalary;
    private double salesAmount;
    private double commissionRate;

    public CommissionEmployee(String name, String id, double base, double sales, double rate) {
        super(name, id);
        this.baseSalary = base;
        this.salesAmount = sales;
        this.commissionRate = rate;
    }

    @Override
    public double calculateMonthlySalary() throws InvalidSalaryException {
        if (commissionRate < 0 || commissionRate > 1) {
            throw new InvalidSalaryException("Commission rate must be between 0 and 1.");
        }
        return baseSalary + (salesAmount * commissionRate);
    }
}
