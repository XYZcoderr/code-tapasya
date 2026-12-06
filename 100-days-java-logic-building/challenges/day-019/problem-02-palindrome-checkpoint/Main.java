import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int number = scanner.nextInt();

        if (number < 0) {
            System.out.println("NO");
        } else {
            int original = number;
            int remaining = number;
            long reversed = 0;

            while (remaining != 0) {
                int digit = remaining % 10;
                reversed = reversed * 10 + digit;
                remaining = remaining / 10;
            }

            System.out.println(reversed == original ? "YES" : "NO");
        }

        scanner.close();
    }
}
