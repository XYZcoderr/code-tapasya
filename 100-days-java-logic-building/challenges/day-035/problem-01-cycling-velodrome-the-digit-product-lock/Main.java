public class Main {
    public static void main(String[] args) {
        boolean found = false;

        for (int number = 10; number <= 99; number++) {
            int tensDigit = number / 10;
            int unitsDigit = number % 10;

            int digitProduct = tensDigit * unitsDigit;

            if (number == 2 * digitProduct) {
                System.out.println(number);
                found = true;
            }
        }

        if (!found) {
            System.out.println(-1);
        }
    }
}
