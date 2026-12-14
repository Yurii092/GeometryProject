package figures;

public class Rhombus extends Figure {
    private double diagonal1;
    private double diagonal2;

    public Rhombus() {
        diagonal1 = 6;
        diagonal2 = 8;
        calculateArea();
        calculatePerimeter();
    }

    public Rhombus(double diagonal1, double diagonal2) {
        this.diagonal1 = diagonal1;
        this.diagonal2 = diagonal2;
        calculateArea();
        calculatePerimeter();
    }

    public double getDiagonal1() {
        return diagonal1;
    }

    public void setDiagonal1(double diagonal1) {
        this.diagonal1 = diagonal1;
    }

    public double getDiagonal2() {
        return diagonal2;
    }

    public void setDiagonal2(double diagonal2) {
        this.diagonal2 = diagonal2;
    }

    @Override
    public void calculateArea() {
        area = (diagonal1 * diagonal2) / 2;
    }

    @Override
    public void calculatePerimeter() {
        double side = Math.sqrt(
            Math.pow(diagonal1 / 2, 2) +
            Math.pow(diagonal2 / 2, 2)
        );

        perimeter = 4 * side;
    }

    @Override
    public void showInfo() {
        System.out.println("Ромб");
        System.out.println("Діагоналі: " + diagonal1 + ", " + diagonal2);
        super.showInfo();
    }
}
