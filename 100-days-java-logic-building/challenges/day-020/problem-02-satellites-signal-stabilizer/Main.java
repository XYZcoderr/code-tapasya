import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int number = scanner.nextInt();

        while (number >= 10) {
            int sum = 0;
            int remaining = number;

            while (remaining > 0) {
                int digit = remaining % 10;
                sum = sum + digit;
                remaining = remaining / 10;
            }

            number = sum;
        }

        System.out.println(number);
        scanner.close();
    }
}
