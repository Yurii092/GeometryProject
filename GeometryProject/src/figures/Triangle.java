package figures;

public class Triangle extends Figure {
    private double a;
    private double b;
    private double c;

    public Triangle() {
        a = 3;
        b = 4;
        c = 5;
        calculateArea();
        calculatePerimeter();
    }

    public Triangle(double a, double b, double c) {
        this.a = a;
        this.b = b;
        this.c = c;
        calculateArea();
        calculatePerimeter();
    }

    public double getA() {
        return a;
    }

    public void setA(double a) {
        this.a = a;
    }

    public double getB() {
        return b;
    }

    public void setB(double b) {
        this.b = b;
    }

    public double getC() {
        return c;
    }

    public void setC(double c) {
        this.c = c;
    }

    @Override
    public void calculateArea() {
        double p = (a + b + c) / 2;
        area = Math.sqrt(p * (p - a) * (p - b) * (p - c));
    }

    @Override
    public void calculatePerimeter() {
        perimeter = a + b + c;
    }

    @Override
    public void showInfo() {
        System.out.println("Трикутник");
        System.out.println("Сторони: " + a + ", " + b + ", " + c);
        super.showInfo();
    }
}
