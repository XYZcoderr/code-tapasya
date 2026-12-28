import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int n = scanner.nextInt();
        long target = scanner.nextLong();

        int[] strength = new int[n];

        for (int i = 0; i < n; i++) {
            strength[i] = scanner.nextInt();
        }

        StringBuilder result = new StringBuilder();

        for (int i = 0; i < n - 2; i++) {
            for (int j = i + 1; j < n - 1; j++) {
                for (int k = j + 1; k < n; k++) {
                    long total = (long) strength[i] + strength[j] + strength[k];

                    if (total == target) {
                        result.append(i)
                              .append(" ")
                              .append(j)
                              .append(" ")
                              .append(k)
                              .append("\n");
                    }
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
