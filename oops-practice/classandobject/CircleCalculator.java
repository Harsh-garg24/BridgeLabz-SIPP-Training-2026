/** Level 1: calculates a circle's area and circumference. */
public class CircleCalculator {
    public static void main(String[] args) {
        Circle circle = new Circle(7);
        circle.displayMeasurements();
    }
}

class Circle {
    private double radius;
    public Circle(double radius) { this.radius = radius; }
    public double getRadius() { return radius; }
    public void setRadius(double radius) { this.radius = radius; }
    public double calculateArea() { return Math.PI * radius * radius; }
    public double calculateCircumference() { return 2 * Math.PI * radius; }
    public void displayMeasurements() {
        System.out.printf("Area: %.2f%nCircumference: %.2f%n", calculateArea(), calculateCircumference());
    }
}
