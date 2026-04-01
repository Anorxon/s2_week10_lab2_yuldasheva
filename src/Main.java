import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        //problem 1
        Scanner scanner = new Scanner(System.in);
        SafeCalculator calculator = new SafeCalculator();
        while (true) {
            System.out.print("Enter first number: ");
            String input1 = scanner.next();
            if (input1.trim().equalsIgnoreCase("exit")) {
                System.out.println("Goodbye!");
                break;
            }
            System.out.print("Enter second number: ");
            String input2 = scanner.next();
            if (input2.trim().equalsIgnoreCase("exit")) {
                System.out.println("Goodbye!");
                break;
            }
            calculator.calculate(input1, input2);
            break;
        }

        //problem 2
        BankAccount account = new BankAccount(500.00);
        System.out.printf("Balance: $%.2f%n", account.getBalance());
        double[] withdrawals = {200.00, 400.00, 100.00};
        for (double amount : withdrawals) {
            try {
                account.withdraw(amount);
                System.out.printf("Withdrew $%.2f. Remaining balance: $%.2f%n",
                        amount, account.getBalance());
            } catch (InsufficientFundsException e) {
                System.out.println(e.getMessage());
            }
        }

        //problem 3
        StudentFileReader reader = new StudentFileReader();
        reader.readAndDisplay("students.txt");

        //problem 4
        FileLogger logger = new FileLogger();
        try {
            logger.writeLog("log.txt", "User logged in.");
        } catch (RuntimeException e) {
            System.out.println("Caught in main: " + e.getMessage());
        }

        //problem 5
        Shape[] shapes = {
                new Circle("Red", 5.0),
                new Circle("Blue", 3.0),
                new Rectangle("Green", 4.0, 6.0),
                new Rectangle("Yellow", 2.0, 10.0),
                new Triangle("Purple", 3.0, 4.0, 5.0),
                new Triangle("Orange", 6.0, 8.0, 10.0)
        };
        ShapeDemo demo = new ShapeDemo();
        demo.runAnalysis(shapes);

        //problem 6
        Printable[] inventory = {
                new Product("Notebook", 4.50),
                new TaxableProduct("Desk Lamp", 30.00),
                new DigitalProduct("Java Guide", 50.00, "http://java.com/ebook"),
                new TaxableProduct("Water Bottle", 15.00),
                new DigitalProduct("Pro License", 120.00, "http://store.com/pro")
        };
        StoreDemo demo1 = new StoreDemo();
        demo1.processInventory(inventory);

        //problem 7
        Employee[] staff = {
                new FullTimeEmployee("Alice", "FT01", 60000),      // Valid
                new FullTimeEmployee("Bob", "FT02", -100),         // Invalid: salary <= 0 [1]
                new PartTimeEmployee("Charlie", "PT01", 20, 80),   // Valid
                new PartTimeEmployee("David", "PT02", 15, 0),      // Invalid: zero hours [1]
                new CommissionEmployee("Eve", "CE01", 2000, 5000, 0.1), // Valid
                new CommissionEmployee("Frank", "CE02", 2000, 5000, 1.2) // Invalid: rate > 1 [1]
        };
        PayrollApp app = new PayrollApp();
        double totalOutflow = app.calculateTotalOutflow(staff);
        System.out.printf("%nTotal Company Monthly Outflow: $%.2f%n", totalOutflow);

    }
}