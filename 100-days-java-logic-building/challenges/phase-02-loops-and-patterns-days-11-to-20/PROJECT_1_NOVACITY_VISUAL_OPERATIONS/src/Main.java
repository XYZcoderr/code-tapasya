import java.util.Scanner;

public class Main {
    private static final int MAX_DIMENSION = 20;

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean running = true;

        // Keep accepting operations until the operator selects Exit.
        while (running) {
            printMenu();
            System.out.print("Choose an option: ");
            int choice = scanner.nextInt();

            // Each branch reads only the parameters required by that operation.
            switch (choice) {
                case 1:
                    int rows = readValue(scanner, "Enter rows: ");
                    int columns = readValue(scanner, "Enter columns: ");
                    if (validDimensions(rows, columns)) {
                        printGrid(rows, columns);
                    } else {
                        System.out.println("Dimensions must be between 1 and " + MAX_DIMENSION + ".");
                    }
                    break;
                case 2:
                    rows = readValue(scanner, "Enter rows: ");
                    columns = readValue(scanner, "Enter columns: ");
                    if (validDimensions(rows, columns)) {
                        printCheckerboard(rows, columns);
                    } else {
                        System.out.println("Dimensions must be between 1 and " + MAX_DIMENSION + ".");
                    }
                    break;
                case 3:
                    int squareSize = readValue(scanner, "Enter square size: ");
                    if (validDimension(squareSize)) {
                        printHollowSquare(squareSize);
                    } else {
                        System.out.println("Size must be between 1 and " + MAX_DIMENSION + ".");
                    }
                    break;
                case 4:
                    int ladderSize = readValue(scanner, "Enter number of rows: ");
                    if (validDimension(ladderSize)) {
                        printRepeatedRowLadder(ladderSize);
                    } else {
                        System.out.println("Size must be between 1 and " + MAX_DIMENSION + ".");
                    }
                    break;
                case 5:
                    int triangleSize = readValue(scanner, "Enter number of rows: ");
                    if (validDimension(triangleSize)) {
                        printConsecutiveTriangle(triangleSize);
                    } else {
                        System.out.println("Size must be between 1 and " + MAX_DIMENSION + ".");
                    }
                    break;
                case 6:
                    int pyramidSize = readValue(scanner, "Enter number of rows: ");
                    if (validDimension(pyramidSize)) {
                        printPyramid(pyramidSize);
                    } else {
                        System.out.println("Size must be between 1 and " + MAX_DIMENSION + ".");
                    }
                    break;
                case 7:
                    int diamondSize = readValue(scanner, "Enter upper-half height: ");
                    if (validDimension(diamondSize)) {
                        printDiamond(diamondSize);
                    } else {
                        System.out.println("Size must be between 1 and " + MAX_DIMENSION + ".");
                    }
                    break;
                case 8:
                    int left = readValue(scanner, "Enter inclusive lower bound: ");
                    int right = readValue(scanner, "Enter inclusive upper bound: ");
                    int divisor = readValue(scanner, "Enter positive divisor: ");
                    if (left <= right && divisor > 0) {
                        System.out.println("Matching values: " + countDivisible(left, right, divisor));
                    } else {
                        System.out.println("Require lower bound <= upper bound and divisor > 0.");
                    }
                    break;
                case 9:
                    running = false;
                    System.out.println("NovaCity console closed.");
                    break;
                default:
                    System.out.println("Choose a menu option from 1 to 9.");
            }
            System.out.println();
        }
        scanner.close();
    }

    private static void printMenu() {
        System.out.println("========================================");
        System.out.println("       NOVACITY VISUAL OPERATIONS       ");
        System.out.println("========================================");
        System.out.println("1. Rectangular operations grid");
        System.out.println("2. Alternating checkerboard");
        System.out.println("3. Hollow square perimeter");
        System.out.println("4. Repeated-row number ladder");
        System.out.println("5. Consecutive-number triangle");
        System.out.println("6. Centered pyramid");
        System.out.println("7. Symmetric diamond");
        System.out.println("8. Count divisible values in a range");
        System.out.println("9. Exit");
    }

    private static int readValue(Scanner scanner, String prompt) {
        System.out.print(prompt);
        return scanner.nextInt();
    }

    private static boolean validDimension(int value) {
        return value >= 1 && value <= MAX_DIMENSION;
    }

    private static boolean validDimensions(int rows, int columns) {
        return validDimension(rows) && validDimension(columns);
    }

    private static void printGrid(int rows, int columns) {
        System.out.println("Operations grid:");
        // Outer loop owns rows; inner loop owns columns.
        for (int row = 1; row <= rows; row++) {
            for (int column = 1; column <= columns; column++) {
                System.out.print("*");
            }
            // Newline belongs after the complete row, not inside the column loop.
            System.out.println();
        }
    }

    private static void printCheckerboard(int rows, int columns) {
        System.out.println("Checkerboard:");
        for (int row = 1; row <= rows; row++) {
            for (int column = 1; column <= columns; column++) {
                // One-based coordinate sum even => X; odd => O.
                if ((row + column) % 2 == 0) {
                    System.out.print("X");
                } else {
                    System.out.print("O");
                }
            }
            System.out.println();
        }
    }

    private static void printHollowSquare(int size) {
        System.out.println("Hollow square:");
        for (int row = 1; row <= size; row++) {
            for (int column = 1; column <= size; column++) {
                // A cell is on at least one of the four edges.
                boolean boundary = row == 1 || row == size
                        || column == 1 || column == size;
                System.out.print(boundary ? "*" : " ");
            }
            System.out.println();
        }
    }

    private static void printRepeatedRowLadder(int size) {
        System.out.println("Repeated-row number ladder:");
        for (int row = 1; row <= size; row++) {
            for (int repetition = 1; repetition <= row; repetition++) {
                if (repetition > 1) {
                    System.out.print(" ");
                }
                System.out.print(row);
            }
            System.out.println();
        }
    }

    private static void printConsecutiveTriangle(int size) {
        System.out.println("Consecutive-number triangle:");
        int nextNumber = 1;
        for (int row = 1; row <= size; row++) {
            for (int column = 1; column <= row; column++) {
                if (column > 1) {
                    System.out.print(" ");
                }
                // Keep this counter outside the loops so it continues across rows.
                System.out.print(nextNumber);
                nextNumber++;
            }
            System.out.println();
        }
    }

    private static void printPyramid(int size) {
        System.out.println("Centered pyramid:");
        for (int row = 1; row <= size; row++) {
            for (int space = 1; space <= size - row; space++) {
                System.out.print(" ");
            }
            int stars = 2 * row - 1;
            for (int star = 1; star <= stars; star++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }

    private static void printDiamond(int size) {
        System.out.println("Symmetric diamond:");
        // Expanding half includes the middle row.
        for (int row = 1; row <= size; row++) {
            printDiamondRow(size, row);
        }
        // Begin at size - 1 so the middle row is not duplicated.
        for (int row = size - 1; row >= 1; row--) {
            printDiamondRow(size, row);
        }
    }

    private static void printDiamondRow(int size, int row) {
        for (int space = 1; space <= size - row; space++) {
            System.out.print(" ");
        }
        for (int star = 1; star <= 2 * row - 1; star++) {
            System.out.print("*");
        }
        System.out.println();
    }

    private static int countDivisible(int left, int right, int divisor) {
        int count = 0;
        // <= includes the right endpoint.
        for (int value = left; value <= right; value++) {
            if (value % divisor == 0) {
                count++;
            }
        }
        return count;
    }
}
