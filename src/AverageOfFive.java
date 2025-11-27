import java.util.Scanner;

public class AverageOfFive{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("=== Average Calculator (5 numbers) ===");

        double sum = 0.0;
        double number;

        // Read 5 numbers from the user
        for (int i = 1; i <= 5; i++) {
            System.out.print("Enter number " + i + ": ");
            number = sc.nextDouble();
            sum += number;
        }

        double average = sum / 5.0;

        System.out.println("Sum of the 5 numbers    = " + sum);
        System.out.println("Average of the 5 numbers = " + average);

        sc.close();
    }
}
