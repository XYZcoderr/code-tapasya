import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();

        long sum = 0;

        for (int divisor = 1; divisor <= n / divisor; divisor++) {
            if (n % divisor == 0) {
                int pairedDivisor = n / divisor;

                if (divisor < n) {
                    sum += divisor;
                }

                if (pairedDivisor != divisor && pairedDivisor < n) {
                    sum += pairedDivisor;
                }
            }
        }

        if (sum == n) {
            System.out.println("PERFECT");
        } else {
            System.out.println("NOT PERFECT");
        }
    }
}
