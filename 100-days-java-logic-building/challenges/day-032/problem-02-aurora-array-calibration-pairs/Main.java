import java.util.Arrays;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int n = scanner.nextInt();
        long target = scanner.nextLong();

        int[] values = new int[n];

        for (int i = 0; i < n; i++) {
            values[i] = scanner.nextInt();
        }

        Arrays.sort(values);

        StringBuilder result = new StringBuilder();

        for (int i = 0; i < n - 1; i++) {
            if (i > 0 && values[i] == values[i - 1]) {
                continue;
            }

            for (int j = i + 1; j < n; j++) {
                if (j > i + 1 && values[j] == values[j - 1]) {
                    continue;
                }

                long sum = (long) values[i] + values[j];

                if (sum == target) {
                    result.append(values[i])
                          .append(" ")
                          .append(values[j])
                          .append("\n");
                } else if (sum > target) {
                    break;
                }
            }
        }

        if (result.length() == 0) {
            System.out.println(-1);
        } else {
            System.out.print(result);
        }

        scanner.close();
    }
}
