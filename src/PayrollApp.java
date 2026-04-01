public class PayrollApp {
    public double calculateTotalOutflow(Employee[] staff) {
        double total = 0;
        System.out.println("--- Employee Payroll Processing ---");

        for (Employee e : staff) {
            total += e.printPaySlip();
        }

        return total;
    }
}