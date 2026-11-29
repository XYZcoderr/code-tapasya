import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int number = scanner.nextInt();
        int k = scanner.nextInt();

        boolean compatible = true;

        for (int i = 0; i < k; i++) {
            int divisor = scanner.nextInt();

            if (number % divisor != 0) {
                compatible = false;
            }
        }

        if (compatible) {
            System.out.println("COMPATIBLE");
        } else {
            System.out.println("NOT_COMPATIBLE");
        }

        scanner.close();
    }
}
