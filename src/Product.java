class Product implements Printable {//problem 6
    protected String name;
    protected double price;

    public Product(String name, double price) {
        this.name = name;
        this.price = price;
    }

    @Override
    public void print() {
        System.out.printf("Product: %s | Base Price: $%.2f%n", name, price);
    }
}