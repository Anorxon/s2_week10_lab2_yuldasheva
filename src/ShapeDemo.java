public class ShapeDemo {//problem 5
    public Shape findLargest(Shape[] shapes) {
        if (shapes == null || shapes.length == 0) return null;
        Shape largest = shapes[0];
        for (Shape s : shapes) {
            if (s.getArea() > largest.getArea()) {
                largest = s;
            }
        }
        return largest;
    }

    public void runAnalysis(Shape[] shapes) {
        double totalArea = 0;

        for (Shape s : shapes) {
            s.displayInfo();
            totalArea += s.getArea();
        }
        Shape largest = findLargest(shapes);
        System.out.println("\nShape with the largest area:");
        if (largest != null) {
            largest.displayInfo();
        }

        System.out.printf("%nTotal combined area: %.2f%n", totalArea);
    }
}
