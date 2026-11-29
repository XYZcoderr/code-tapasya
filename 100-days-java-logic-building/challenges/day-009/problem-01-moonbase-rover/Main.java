import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int battery = scanner.nextInt();
        String terrain = scanner.next();
        int sensor = scanner.nextInt();

        if (battery < 20) {
            System.out.println("RETURN_TO_BASE");
        } else if (terrain.equals("STORM")) {
            System.out.println("SHELTER");
        } else if (terrain.equals("ROCKY")) {
            if (sensor == 1) {
                System.out.println("PROCEED_SLOWLY");
            } else {
                System.out.println("SHELTER");
            }
        } else {
            if (battery >= 60) {
                System.out.println("EXPLORE");
            } else {
                System.out.println("PROCEED_CAUTIOUSLY");
            }
        }

        scanner.close();
    }
}
