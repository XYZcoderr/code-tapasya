import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int number = scanner.nextInt();
        int reversed = 0;
        boolean overflow = false;

        while (number != 0) {
            int digit = number % 10;

            if (reversed > Integer.MAX_VALUE / 10
                    || (reversed == Integer.MAX_VALUE / 10 && digit > 7)
                    || reversed < Integer.MIN_VALUE / 10
                    || (reversed == Integer.MIN_VALUE / 10 && digit < -8)) {
                overflow = true;
                break;
            }

            reversed = reversed * 10 + digit;
            number = number / 10;
        }

        System.out.println(overflow ? "OVERFLOW" : reversed);
        scanner.close();
    }
}
