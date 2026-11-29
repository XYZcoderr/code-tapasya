import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int scoreA = scanner.nextInt();
        int scoreB = scanner.nextInt();
        int scoreC = scanner.nextInt();

        int highest = scoreA;

        if (scoreB > highest) {
            highest = scoreB;
        }

        if (scoreC > highest) {
            highest = scoreC;
        }

        int championCount = 0;

        if (scoreA == highest) {
            championCount++;
        }

        if (scoreB == highest) {
            championCount++;
        }

        if (scoreC == highest) {
            championCount++;
        }

        System.out.println(highest);
        System.out.println(championCount);

        scanner.close();
    }
}
