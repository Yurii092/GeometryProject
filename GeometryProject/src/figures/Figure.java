package figures;

public abstract class Figure {
    protected double area;
    protected double perimeter;

    public Figure() {
        area = 0;
        perimeter = 0;
    }

    public Figure(double area, double perimeter) {
        this.area = area;
        this.perimeter = perimeter;
    }

    public double getArea() {
        return area;
    }

    public void setArea(double area) {
        this.area = area;
    }

    public double getPerimeter() {
        return perimeter;
    }

    public void setPerimeter(double perimeter) {
        this.perimeter = perimeter;
    }

    public abstract void calculateArea();

    public abstract void calculatePerimeter();

    public void showInfo() {
        System.out.printf("Площа: %.2f%n", area);
        System.out.printf("Периметр: %.2f%n", perimeter);
    }
}
