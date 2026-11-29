import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int speedA = scanner.nextInt();
        int speedB = scanner.nextInt();

        if (speedA > speedB) {
            System.out.println("ENGINE_A");
        } else if (speedB > speedA) {
            System.out.println("ENGINE_B");
        } else {
            System.out.println("TIE");
        }

        scanner.close();
    }
}
