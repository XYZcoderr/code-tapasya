import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int scanSuccessful = scanner.nextInt();
        int oversized = scanner.nextInt();
        String destination = scanner.next();
        int fragile = scanner.nextInt();

        if (scanSuccessful == 0) {
            System.out.println("MANUAL_INSPECTION");
        } else if (oversized == 1) {
            System.out.println("SPECIAL_BELT");
        } else if (destination.equals("INTERNATIONAL")) {
            System.out.println("CUSTOMS_BELT");
        } else {
            if (fragile == 1) {
                System.out.println("CARE_HANDLING_BELT");
            } else {
                System.out.println("STANDARD_BELT");
            }
        }

        scanner.close();
    }
}
