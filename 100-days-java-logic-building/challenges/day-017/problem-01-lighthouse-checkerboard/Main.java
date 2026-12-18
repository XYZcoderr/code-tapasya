
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        int number = scanner.nextInt();

        long reverse = 0;


        // Reverse the digits
        while (number != 0) {

            int lastDigit = number % 10;

            reverse = reverse * 10 + lastDigit;

            number = number / 10;
        }

        // Check whether the reversed number fits in int range
        if (reverse < Integer.MIN_VALUE || reverse > Integer.MAX_VALUE) {
            System.out.println("OVERFLOW");
        } else {
            System.out.println(reverse);
        }

        scanner.close();
    }
}
