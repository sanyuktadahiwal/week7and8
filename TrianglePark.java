import java.util.Scanner;
public class TrianglePark{
    public static double kms(double distance, double perimeter){
        return distance / perimeter;
    }
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter the lengths of the three sides of the triangle (in metres): ");
        double a = scanner.nextDouble();
        double b = scanner.nextDouble();
        double c = scanner.nextDouble();

        double perimeter = a + b + c;
        double distance = 5000;

        double rounds = kms(distance, perimeter);
        System.out.printf("You can run %.2f rounds around the triangle to cover 5 kilometers.%n", rounds);
        scanner.close();

    }
}
