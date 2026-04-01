public class StoreDemo {
    public void processInventory(Printable[] inventory) {
        double totalTaxCollected = 0;

        System.out.println("--- Store Inventory Report ---");
        for (Printable item : inventory) {
            item.print();

            if (item instanceof Taxable) {
                totalTaxCollected += ((Taxable) item).calculateTax();
            }
        }

        System.out.println("-------------------------------");
        System.out.printf("Total Tax Collected: $%.2f%n", totalTaxCollected);
    }
}

