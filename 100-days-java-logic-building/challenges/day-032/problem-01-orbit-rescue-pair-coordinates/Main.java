import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int n = scanner.nextInt();
        long target = scanner.nextLong();

        int[] mass = new int[n];

        for (int i = 0; i < n; i++) {
            mass[i] = scanner.nextInt();
        }

        StringBuilder result = new StringBuilder();

        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                long combinedMass = (long) mass[i] + mass[j];

                if (combinedMass == target) {
                    result.append(i)
                          .append(" ")
                          .append(j)
                          .append("\n");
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
