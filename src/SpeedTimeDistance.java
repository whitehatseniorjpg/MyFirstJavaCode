import java.util.Scanner;

public class SpeedTimeDistance {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("=== Speed - Time - Distance Calculator ===");
        System.out.println("What do you want to calculate?");
        System.out.println("1. Speed");
        System.out.println("2. Time");
        System.out.println("3. Distance");
        System.out.print("Enter your choice (1-3): ");
        int choice = sc.nextInt();

        double speed, time, distance;

        switch (choice) {
            case 1: // Calculate Speed = Distance / Time
                System.out.print("Enter distance: ");
                distance = sc.nextDouble();
                System.out.print("Enter time: ");
                time = sc.nextDouble();

                if (time == 0) {
                    System.out.println("Time cannot be zero.");
                } else {
                    speed = distance / time;
                    System.out.println("Calculated Speed = " + speed);
                }
                break;

            case 2: // Calculate Time = Distance / Speed
                System.out.print("Enter distance: ");
                distance = sc.nextDouble();
                System.out.print("Enter speed: ");
                speed = sc.nextDouble();

                if (speed == 0) {
                    System.out.println("Speed cannot be zero.");
                } else {
                    time = distance / speed;
                    System.out.println("Calculated Time = " + time);
                }
                break;

            case 3: // Calculate Distance = Speed * Time
                System.out.print("Enter speed: ");
                speed = sc.nextDouble();
                System.out.print("Enter time: ");
                time = sc.nextDouble();

                distance = speed * time;
                System.out.println("Calculated Distance = " + distance);
                break;

            default:
                System.out.println("Invalid choice!");
        }

        sc.close();
    }
}
