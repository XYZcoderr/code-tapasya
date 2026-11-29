import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int charge = scanner.nextInt();
        int minimumSafe = scanner.nextInt();
        int maximumSafe = scanner.nextInt();

        if (charge >= minimumSafe && charge <= maximumSafe) {
            System.out.println("LAUNCH");
        } else {
            System.out.println("HOLD");
        }

        scanner.close();
    }
}
