import java.util.Locale;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Locale.setDefault(Locale.ROOT); // чтобы вещественные числа можно было вводить через точку, а не через запятую

        Scanner scanner = new Scanner(System.in);
        System.out.print("Введите длину окружности: ");
        double l = scanner.nextDouble();

        Circle result = calculateCircleProperties(l);
        System.out.printf("Радиус %.2f, площадь %.2f", result.radius, result.area);
    }

    public static Circle calculateCircleProperties(double l) {
        Circle circle = new Circle();
        circle.radius = l / (2 * Math.PI);
        circle.area = Math.PI * Math.pow(circle.radius, 2);
        return circle;
    }

    public static class Circle {
        public double radius;
        public double area;
    }
}