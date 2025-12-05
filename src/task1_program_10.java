import java.util.Scanner;

public class task1_program_10 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the Circle Radius:");
        double radius = sc.nextDouble();
        System.out.printf("Circumference: %.2f\n", calculateCircumference(radius));
        System.out.printf("Area: %.2f\n", calculateArea(radius));
    }

    static double calculateCircumference(double r) {
        return 2 * Math.PI * r;
    }

    static double calculateArea(double r) {
        return Math.PI * r * r;
    }
}
