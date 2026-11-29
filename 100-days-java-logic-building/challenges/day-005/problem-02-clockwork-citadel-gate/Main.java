import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        boolean keycardValid = scanner.nextInt() == 1;
        boolean biometricPassed = scanner.nextInt() == 1;
        boolean emergencyCodeValid = scanner.nextInt() == 1;
        boolean supervisorOverride = scanner.nextInt() == 1;
        boolean lockdownActive = scanner.nextInt() == 1;

        boolean standardAuthorization = keycardValid && biometricPassed;
        boolean emergencyAuthorization = emergencyCodeValid && supervisorOverride;

        boolean shouldUnlock = !lockdownActive
                && (standardAuthorization || emergencyAuthorization);

        if (shouldUnlock) {
            System.out.println("UNLOCK");
        } else {
            System.out.println("REMAIN_LOCKED");
        }

        scanner.close();
    }
}
