import Java.util.Scanner;
public class UnitConvertor {
    public static double convertKmToMiles(double km) {
        double km2miles = 0.621371;
        return km * km2miles;
    }
    public static double convertMilesToKm(double miles) {
        double km2miles = 0.621371;
        return miles / km2miles;
    }
    public static double convertMetrestoFeet(double meters) {
        double meters2feet = 3.28084;
        return meters * meters2feet;
    }
    public static double convertFeetToMeters(double feet) {
        double meters2feet = 3.28084;
        return feet / meters2feet;
    }
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter the value to convert:");
        double value = scanner.nextDouble();
        System.out.println("Choose the conversion type:");
        System.out.println("1. Kilometers to Miles");
        System.out.println("2. Miles to Kilometers");
        System.out.println("3. Meters to Feet");
        System.out.println("4. Feet to Meters");
        int choice = scanner.nextInt();
        double result = 0;
        switch (choice) {
            case 1:
                result = convertKmToMiles(value);
                System.out.println(value + " kilometers is equal to " + result + " miles.");
                break;
            case 2:
                result = convertMilesToKm(value);
                System.out.println(value + " miles is equal to " + result + " kilometers.");
                break;
            case 3:
                result = convertMetrestoFeet(value);
                System.out.println(value + " meters is equal to " + result + " feet.");
                break;
            case 4:
                result = convertFeetToMeters(value);
                System.out.println(value + " feet is equal to " + result + " meters.");
                break;
            default:
                System.out.println("Invalid choice.");
        }
        scanner.close();
    }
}