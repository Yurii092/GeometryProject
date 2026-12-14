package figures;

public class Circle extends Figure {
    private double radius;

    public Circle() {
        radius = 5;
        calculateArea();
        calculatePerimeter();
    }

    public Circle(double radius) {
        this.radius = radius;
        calculateArea();
        calculatePerimeter();
    }

    public double getRadius() {
        return radius;
    }

    public void setRadius(double radius) {
        this.radius = radius;
    }

    @Override
    public void calculateArea() {
        area = Math.PI * radius * radius;
    }

    @Override
    public void calculatePerimeter() {
        perimeter = 2 * Math.PI * radius;
    }

    @Override
    public void showInfo() {
        System.out.println("Круг");
        System.out.println("Радіус: " + radius);
        System.out.printf("Площа: %.2f%n", area);
        System.out.printf("Довжина кола: %.2f%n", perimeter);
    }
}
