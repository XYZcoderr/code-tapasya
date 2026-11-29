import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        boolean powerAvailable = scanner.nextInt() == 1;
        boolean stormDetected = scanner.nextInt() == 1;
        boolean distressSignal = scanner.nextInt() == 1;
        boolean maintenanceMode = scanner.nextInt() == 1;

        boolean shouldActivate = powerAvailable
                && (stormDetected || distressSignal)
                && !maintenanceMode;

        if (shouldActivate) {
            System.out.println("ACTIVATE");
        } else {
            System.out.println("STANDBY");
        }

        scanner.close();
    }
}
