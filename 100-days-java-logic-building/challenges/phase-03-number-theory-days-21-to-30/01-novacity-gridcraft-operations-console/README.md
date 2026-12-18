# NovaCity GridCraft — Urban Operations Console

A beginner-friendly Java project showing how nested loops turn coordinate rules into useful visual layouts.

## Run

```bash
javac src/Main.java
java -cp src Main
```

Input:
```text
3 4 4 3
```

Expected output:
```text
=== NOVACITY GRIDCRAFT ===
1. CHECKERBOARD
# . # .
. # . #
# . # .
2. HOLLOW CITY BLOCK
* * * *
*     *
*     *
* * * *
3. ROW NUMBER LADDER
1
2 2
3 3 3
4. CENTERED PYRAMID
  *
 ***
*****
5. DIAMOND
  *
 ***
*****
 ***
  *
```

## What problem does it solve?

The project converts dimensions into deterministic text layouts: a checkerboard, hollow square, row ladder, pyramid, and diamond.

## Business rules

See [`docs/BUSINESS_RULES.md`](docs/BUSINESS_RULES.md).

## Architecture

```mermaid
flowchart LR
    A[Input dimensions] --> B[Main]
    B --> C[Checkerboard]
    B --> D[Hollow square]
    B --> E[Number ladder]
    B --> F[Pyramid]
    B --> G[Diamond]
    C --> H[Console]
    D --> H
    E --> H
    F --> H
    G --> H
```

The Mermaid source is also available in `docs/diagrams/`.

## Learn the implementation

- [Problem statement](docs/PROBLEM_STATEMENT.md)
- [Business rules](docs/BUSINESS_RULES.md)
- [Algorithm walkthrough](docs/ALGORITHM_WALKTHROUGH.md)
- [Learning guide](docs/LEARNING_GUIDE.md)
- [Test cases](docs/TEST_CASES.md)

## Complexity

The rectangular checkerboard takes O(rows × columns). Square and pyramid renderers take O(n²) time because they print a quadratic number of cells or characters. Auxiliary algorithmic space is O(1).
