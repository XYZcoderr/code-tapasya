import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int remaining = scanner.nextInt();

        int largestPrimeFactor = 1;
        int candidate = 2;

        while (candidate <= remaining / candidate) {
            while (remaining % candidate == 0) {
                largestPrimeFactor = candidate;
                remaining /= candidate;
            }
            candidate++;
        }

        if (remaining > 1) {
            largestPrimeFactor = remaining;
        }

        System.out.println(largestPrimeFactor);
    }
}
