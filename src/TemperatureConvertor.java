import java.util.Scanner;

public class TemperatureConvertor {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("=== Temperature Conversion Utility ===");
        System.out.println("Choose input unit:");
        System.out.println("1. Celsius");
        System.out.println("2. Fahrenheit");
        System.out.println("3. Kelvin");
        System.out.print("Enter your choice (1-3): ");
        int choice = sc.nextInt();

        System.out.print("Enter temperature value: ");
        double temp = sc.nextDouble();

        double celsius, fahrenheit, kelvin;

        switch (choice) {
            case 1: // Celsius is given
                celsius = temp;
                fahrenheit = (celsius * 9.0 / 5.0) + 32.0;
                kelvin = celsius + 273.15;
                break;
            case 2: // Fahrenheit is given
                fahrenheit = temp;
                celsius = (fahrenheit - 32.0) * 5.0 / 9.0;
                kelvin = celsius + 273.15;
                break;
            case 3: // Kelvin is given
                kelvin = temp;
                celsius = kelvin - 273.15;
                fahrenheit = (celsius * 9.0 / 5.0) + 32.0;
                break;
            default:
                System.out.println("Invalid choice!");
                sc.close();
                return;
        }

        System.out.println("\nConverted Temperatures:");
        System.out.println("Celsius    : " + celsius);
        System.out.println("Fahrenheit : " + fahrenheit);
        System.out.println("Kelvin     : " + kelvin);

        sc.close();
    }
}
