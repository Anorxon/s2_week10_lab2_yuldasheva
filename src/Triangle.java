public class Triangle extends Shape {//problem 5
    private double sideA, sideB, sideC;

    public Triangle(String color, double a, double b, double c) {
        super(color);
        this.sideA = a;
        this.sideB = b;
        this.sideC = c;
    }

    @Override
    public double getPerimeter() { return sideA + sideB + sideC; }

    @Override
    public double getArea() {
        double s = getPerimeter() / 2;
        return Math.sqrt(s * (s - sideA) * (s - sideB) * (s - sideC));
    }
}