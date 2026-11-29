import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int age = scanner.nextInt();
        int zones = scanner.nextInt();
        int card = scanner.nextInt();
        int peak = scanner.nextInt();

        if (age < 0 || age > 120 || zones < 1 || zones > 4
                || (card != 0 && card != 1)
                || (peak != 0 && peak != 1)) {
            System.out.println("INVALID_JOURNEY");
        } else {
            int baseFare;

            if (zones == 1) {
                baseFare = 10;
            } else if (zones == 2) {
                baseFare = 18;
            } else if (zones == 3) {
                baseFare = 25;
            } else {
                baseFare = 30;
            }

            int fare = baseFare;

            if (age < 12) {
                fare = fare - (fare * 50 / 100);
            } else if (age >= 60) {
                fare = fare - (fare * 30 / 100);
            }

            if (card == 1) {
                fare = fare - (fare * 10 / 100);
            }

            if (peak == 1) {
                fare = fare + (baseFare * 20 / 100);
            }

            System.out.println(fare);
        }

        scanner.close();
    }
}
