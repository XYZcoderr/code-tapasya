import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean running = true;

        // Continue offering numeric tools until the operator chooses Exit.
        while (running) {
            printMenu();
            System.out.print("Choose an option: ");
            int choice = scanner.nextInt();

            switch (choice) {
                case 1:
                    int countInput = readInteger(scanner);
                    System.out.println("Digit count: " + countDigits(countInput));
                    break;
                case 2:
                    int sumInput = readInteger(scanner);
                    System.out.println("Digit sum: " + sumDigits(sumInput));
                    break;
                case 3:
                    int reverseInput = readInteger(scanner);
                    String reverseResult = reverseInteger(reverseInput);
                    System.out.println("Reversed value: " + reverseResult);
                    break;
                case 4:
                    int palindromeInput = readInteger(scanner);
                    if (palindromeInput < 0) {
                        System.out.println("Negative values are not accepted for palindrome checking.");
                    } else {
                        System.out.println("Palindrome: " + isPalindrome(palindromeInput));
                    }
                    break;
                case 5:
                    int stabilizeInput = readInteger(scanner);
                    if (stabilizeInput < 0) {
                        System.out.println("Enter a non-negative value for stabilization.");
                    } else {
                        System.out.println("Stabilized value: " + digitalRootByLoops(stabilizeInput));
                    }
                    break;
                case 6:
                    running = false;
                    System.out.println("DeepSpace toolkit closed.");
                    break;
                default:
                    System.out.println("Choose a menu option from 1 to 6.");
            }
            System.out.println();
        }

        scanner.close();
    }

    private static void printMenu() {
        System.out.println("========================================");
        System.out.println("     DEEPSPACE NUMERIC INTELLIGENCE     ");
        System.out.println("========================================");
        System.out.println("1. Count decimal digits");
        System.out.println("2. Sum decimal digits");
        System.out.println("3. Reverse signed integer safely");
        System.out.println("4. Check non-negative integer palindrome");
        System.out.println("5. Stabilize using repeated digit sums");
        System.out.println("6. Exit");
    }

    private static int readInteger(Scanner scanner) {
        System.out.print("Enter integer value: ");
        return scanner.nextInt();
    }

    private static long magnitudeOf(int number) {
        // Widen before negation: the magnitude of Integer.MIN_VALUE needs a long.
        return number < 0 ? -(long) number : number;
    }

    private static int countDigits(int number) {
        long remaining = magnitudeOf(number);
        int count = 0;

        // do-while processes zero once, correctly reporting one digit.
        do {
            remaining = remaining / 10;
            count++;
        } while (remaining > 0);

        return count;
    }

    private static int sumDigits(int number) {
        long remaining = magnitudeOf(number);
        int sum = 0;

        // Each iteration moves one digit from remaining into sum.
        while (remaining > 0) {
            int digit = (int) (remaining % 10);
            sum = sum + digit;
            remaining = remaining / 10;
        }

        // For input zero, the loop is skipped and the correct sum is zero.
        return sum;
    }

    private static String reverseInteger(int number) {
        long remaining = magnitudeOf(number);
        long reversed = 0;

        while (remaining > 0) {
            long digit = remaining % 10;

            // A long intermediate allows us to detect int overflow safely.
            reversed = reversed * 10 + digit;
            remaining = remaining / 10;
        }

        // Apply the original sign after reversing the magnitude.
        if (number < 0) {
            reversed = -reversed;
        }

        // Check the exact Java int range before narrowing the long value.
        if (reversed < Integer.MIN_VALUE || reversed > Integer.MAX_VALUE) {
            return "OVERFLOW";
        }

        return String.valueOf((int) reversed);
    }

    private static boolean isPalindrome(int number) {
        if (number < 0) {
            return false;
        }

        long remaining = number;
        long reversed = 0;

        while (remaining > 0) {
            long digit = remaining % 10;
            reversed = reversed * 10 + digit;
            remaining = remaining / 10;
        }

        return number == reversed;
    }

    private static int digitalRootByLoops(int number) {
        int current = number;

        // Repeat complete digit-sum passes while at least two digits remain.
        while (current >= 10) {
            int sum = 0;
            int remaining = current;

            // This inner loop computes exactly one digit sum.
            while (remaining > 0) {
                int digit = remaining % 10;
                sum = sum + digit;
                remaining = remaining / 10;
            }

            // The completed transformation becomes the next current value.
            current = sum;
        }

        return current;
    }
}
