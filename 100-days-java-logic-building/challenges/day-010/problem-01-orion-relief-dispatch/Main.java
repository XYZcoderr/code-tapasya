import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int emergencyLevel = scanner.nextInt();
        int depotAvailable = scanner.nextInt();
        int floodRisk = scanner.nextInt();
        int priorityPass = scanner.nextInt();

        if (emergencyLevel < 1 || emergencyLevel > 5) {
            System.out.println("INVALID_REQUEST");
        } else if (depotAvailable == 0) {
            System.out.println("DEPOT_UNAVAILABLE");
        } else if (emergencyLevel == 5) {
            System.out.println("CRITICAL_RESPONSE");
        } else if (floodRisk == 1) {
            System.out.println("FLOOD_RESPONSE");
        } else if (emergencyLevel >= 3 && priorityPass == 1) {
            System.out.println("PRIORITY_RESPONSE");
        } else {
            System.out.println("STANDARD_RESPONSE");
        }

        scanner.close();
    }
}
