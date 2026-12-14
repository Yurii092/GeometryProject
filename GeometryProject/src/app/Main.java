package app;

import figures.*;

public class Main {
    public static void main(String[] args) {

        System.out.println("=== ГЕОМЕТРИЧНІ ФІГУРИ ===\n");

        // Створення трикутників
        Triangle triangle1 = new Triangle();
        Triangle triangle2 = new Triangle(5, 5, 6);

        // Створення кругів
        Circle circle1 = new Circle();
        Circle circle2 = new Circle(7);

        // Створення ромбів
        Rhombus rhombus1 = new Rhombus();
        Rhombus rhombus2 = new Rhombus(10, 12);

        // Виведення інформації про фігури
        System.out.println("--- Трикутники ---");
        triangle1.showInfo();
        System.out.println();
        triangle2.showInfo();

        System.out.println("\n--- Круги ---");
        circle1.showInfo();
        System.out.println();
        circle2.showInfo();

        System.out.println("\n--- Ромби ---");
        rhombus1.showInfo();
        System.out.println();
        rhombus2.showInfo();

        System.out.println("\n=== КІНЕЦЬ ПРОГРАМИ ===");
    }
}
