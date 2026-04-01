class DigitalProduct extends TaxableProduct {//problem 6
    private String downloadUrl;

    public DigitalProduct(String name, double price, String downloadUrl) {
        super(name, price);
        this.downloadUrl = downloadUrl;
    }

    @Override
    public void print() {
        super.print();
        System.out.println("   -> Download at: " + downloadUrl);
    }
}
