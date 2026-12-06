# The Lighthouse Checkerboard

**Problem ID:** `JAVA100-D017-P01`  
**Day:** 17 of 100  
**Topic:** Alternating Patterns  
**Difficulty:** Beginner  
**Language:** Java

## The story

A coastal lighthouse has installed a new floor panel in its visitor gallery. The panel is made of square tiles arranged in a grid. To help visitors understand the alternating flashes of the lighthouse, adjacent tiles must use opposite symbols.

The installation team uses two symbols:

- `X` for a bright tile.
- `O` for a dim tile.

The top-left tile is always bright (`X`). Every tile directly beside it horizontally or vertically must use the other symbol. The alternation continues across the entire square panel.

The display controller receives the side length and prints the tile layout.

## Problem Statement

Given an integer `N`, print an `N` by `N` checkerboard pattern using the characters `X` and `O`.

The top-left position must contain `X`.

For every position:

- If the sum of its one-based row number and one-based column number is even, print `X`.
- Otherwise, print `O`.

Print exactly `N` rows and exactly `N` characters in each row. Do not put spaces between symbols.

## Input Format

A single integer `N`, representing both the number of rows and the number of columns.

## Output Format

Print exactly `N` lines. Each line must contain exactly `N` characters, using only `X` and `O`.

Do not print spaces between characters, labels, or extra blank lines.

## Constraints

- `1 <= N <= 100`

## Example 1

**Input**
```text
5
```

**Output**
```text
XOXOX
OXOXO
XOXOX
OXOXO
XOXOX
```

**Explanation**

The top-left cell is at row `1`, column `1`. Its coordinate sum is `2`, which is even, so it contains `X`.

Moving one position to the right or down changes the parity of the coordinate sum. Therefore, the symbol changes at every horizontal and vertical step.

## Example 2

**Input**
```text
4
```

**Output**
```text
XOXO
OXOX
XOXO
OXOX
```

**Explanation**

Every row alternates between the two symbols. The starting symbol changes from `X` to `O` in each new row, preserving the checkerboard arrangement.

## Example 3

**Input**
```text
1
```

**Output**
```text
X
```

**Explanation**

The grid contains only the top-left cell, so the output is one `X`.

## Starter Code

```java
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int n = scanner.nextInt();

        // Write your nested loop and parity logic here.

        scanner.close();
    }
}
```

<details>
<summary><strong>Important Notes</strong></summary>

- Row and column numbering starts at `1`.
- The top-left cell must be `X`.
- Symbols alternate horizontally and vertically.
- Diagonal neighbors are allowed to have the same symbol.
- There are no spaces between symbols.
- Every output row contains exactly `N` characters.

</details>

<details>
<summary><strong>What This Problem Is Testing</strong></summary>

This problem teaches how to represent alternation using coordinate parity.

Instead of manually switching symbols after every print operation, determine the symbol from the current row and column:

`(row + column) % 2 == 0`

This condition is true exactly at positions that must contain `X`.

</details>
