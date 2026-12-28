import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        String mode = scanner.next();
        int n = scanner.nextInt();
        int target = scanner.nextInt();

        // Validate the mode and input size before allocating the array.
        if ((!mode.equals("PAIR") && !mode.equals("TRIO")) || n < 1 || n > 250) {
            System.out.println("Invalid input");
            scanner.close();
            return;
        }

        int[] weights = new int[n];
        for (int index = 0; index < n; index++) {
            weights[index] = scanner.nextInt();
        }

        boolean found = false;

        if (mode.equals("PAIR")) {
            // The second index starts after the first, so each pair is considered once.
            for (int first = 0; first < n; first++) {
                for (int second = first + 1; second < n; second++) {
                    long sum = (long) weights[first] + weights[second];

                    if (sum == target) {
                        System.out.println("(" + first + ", " + second + ") -> " + sum);
                        found = true;
                    }
                }
            }
        } else {
            // Three strictly increasing indices represent one unique physical trio.
            for (int first = 0; first < n; first++) {
                for (int second = first + 1; second < n; second++) {
                    for (int third = second + 1; third < n; third++) {
                        long sum = (long) weights[first] + weights[second] + weights[third];

                        if (sum == target) {
                            System.out.println("(" + first + ", " + second + ", " + third + ") -> " + sum);
                            found = true;
                        }
                    }
                }
            }
        }

        if (!found) {
            System.out.println("No matching dispatch");
        }

        scanner.close();
    }
}
