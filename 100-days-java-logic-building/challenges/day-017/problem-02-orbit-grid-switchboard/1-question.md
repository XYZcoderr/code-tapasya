# The Orbit Grid Switchboard

**Problem ID:** `JAVA100-D017-P02`  
**Day:** 17 of 100  
**Topic:** Alternating Patterns  
**Difficulty:** Beginner  
**Language:** Java

## The story

A space research laboratory is testing a rectangular switchboard used to simulate signal states across a satellite control grid.

The switchboard has `R` rows and `C` columns. Each cell can display one of two states:

- `A` for an active signal.
- `S` for a standby signal.

The top-left cell is always active. Moving one position horizontally or vertically must switch the state. The pattern must continue correctly even when the grid is not square.

The laboratory wants a reusable program that works for any supported row and column count.

## Problem Statement

Given two integers `R` and `C`, print an `R` by `C` alternating grid using the characters `A` and `S`.

The top-left position must contain `A`.

For each one-based position `(row, column)`:

- Print `A` if `row + column` is even.
- Print `S` if `row + column` is odd.

Print exactly `R` rows, with exactly `C` characters in each row. Do not print spaces between characters.

## Input Format

A single line containing two space-separated integers:

`R C`

where:

- `R` is the number of rows.
- `C` is the number of columns.

## Output Format

Print exactly `R` lines. Each line must contain exactly `C` characters, using only `A` and `S`.

Do not print spaces between characters, labels, or extra blank lines.

## Constraints

- `1 <= R <= 100`
- `1 <= C <= 100`

## Example 1

**Input**
```text
3 6
```

**Output**
```text
ASASAS
SASASA
ASASAS
```

**Explanation**

The grid has three rows and six columns.

The top-left cell `(1, 1)` has an even coordinate sum and receives `A`. Moving right or down changes the parity, so the symbol alternates.

## Example 2

**Input**
```text
4 3
```

**Output**
```text
ASA
SAS
ASA
SAS
```

**Explanation**

The grid has four rows and three columns. The same coordinate rule works even though the number of rows and columns differs.

## Example 3

**Input**
```text
1 5
```

**Output**
```text
ASASA
```

**Explanation**

There is only one row. The symbols alternate horizontally, beginning with `A`.

## Example 4

**Input**
```text
4 1
```

**Output**
```text
A
S
A
S
```

**Explanation**

There is only one column. The symbols alternate vertically, beginning with `A`.

## Starter Code

```java
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int rows = scanner.nextInt();
        int columns = scanner.nextInt();

        // Write your nested loop and parity logic here.

        scanner.close();
    }
}
```

<details>
<summary><strong>Important Notes</strong></summary>

- Row and column numbering starts at `1`.
- `R` and `C` are independent; the grid does not have to be square.
- The top-left cell is always `A`.
- Every horizontal and vertical pair of adjacent cells must have opposite symbols.
- Diagonal neighbors may have the same symbol.
- Do not print spaces between symbols.
- Every row must contain exactly `C` characters.

</details>

<details>
<summary><strong>What This Problem Is Testing</strong></summary>

This problem generalizes a square checkerboard to a rectangular grid.

The coordinate rule does not depend on the grid being square. The outer loop uses `R`, the inner loop uses `C`, and the same parity condition selects the symbol at each position.

</details>
