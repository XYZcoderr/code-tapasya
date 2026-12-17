import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int number = scanner.nextInt();

        if (number <= 1) {
            System.out.println("NOT PRIME");
            return;
        }

        int divisor = 2;
        while (divisor <= number / divisor) {
            if (number % divisor == 0) {
                System.out.println("COMPOSITE");
                System.out.println(divisor + " " + (number / divisor));
                return;
            }
            divisor++;
        }

        System.out.println("PRIME");
    }
}
