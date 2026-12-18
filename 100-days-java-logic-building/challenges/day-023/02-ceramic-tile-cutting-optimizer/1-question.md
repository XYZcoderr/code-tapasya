# The Ceramic Tile Cutting Optimizer

**Day 23 — Greatest Common Divisor**  
**Challenge Extension**

## The story

The restoration team at the Meridian Museum is rebuilding a circular mosaic using two rectangular ceramic panels. The panels have integer side lengths A and B centimetres. To avoid waste, the workshop wants to cut both panels into identical square tiles, using the largest possible tile side length that divides both A and B exactly. Every cut must align with the tile edges; no tile may be fractional, and neither panel may have leftover strips. The cutting machine can only accept one integer setting, so the workshop also wants to know how many identical square tiles each panel will produce. Determine the largest valid tile side and the tile count for each panel.

## Problem statement

Given two positive integers A and B, find their greatest common divisor G. This is the largest possible integer side length of a square tile that can divide both panel dimensions exactly. Then calculate:
- Tiles from panel A = A / G
- Tiles from panel B = B / G

Print G, A / G, and B / G on one line, separated by single spaces.

## Input format

Two positive integers A and B, separated by a space.

## Output format

Print three integers separated by single spaces: the greatest common divisor G, the number of tiles along panel A's measured length A / G, and the number of tiles along panel B's measured length B / G.

## Constraints

1 ≤ A, B ≤ 2,147,483,647

## Examples

### Example 1

**Input**
```text
84 60
```

**Output**
```text
12 7 5
```

**Explanation:** The largest common tile side is 12 cm. The 84 cm panel dimension contains 7 tiles, and the 60 cm dimension contains 5 tiles.

### Example 2

**Input**
```text
18 30
```

**Output**
```text
6 3 5
```

**Explanation:** The greatest common divisor is 6, so the corresponding counts are 18 / 6 = 3 and 30 / 6 = 5.

### Example 3

**Input**
```text
17 29
```

**Output**
```text
1 17 29
```

**Explanation:** The dimensions are coprime, so the largest integer tile side that divides both is 1.

### Example 4

**Input**
```text
25 25
```

**Output**
```text
25 1 1
```

**Explanation:** A 25 cm square tile fits exactly once along each equal dimension.

## Starter Code

```java
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int a = scanner.nextInt();
        int b = scanner.nextInt();

        // Write your decision logic here.

        scanner.close();
    }
}
```

<details>
<summary><strong>Important Notes</strong></summary>

- The greatest common divisor is the largest positive integer that divides every input exactly.
- Both inputs are positive integers.
- All required divisions in the problem are exact integer divisions.
- Print only the required output values; do not print labels or explanations.

</details>

<details>
<summary><strong>What This Problem Is Testing</strong></summary>

This problem tests whether you can apply the Euclidean algorithm to find the largest square tile size (`gcd(a, b)`) while preserving the original dimensions (`originalA`, `originalB`) to compute `originalA / gcd` and `originalB / gcd`.

</details>
