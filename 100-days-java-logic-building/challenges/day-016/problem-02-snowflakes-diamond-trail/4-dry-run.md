# Dry Run — The Snowflake's Diamond Trail

## Example Input

```text
4
```

The upper half contains four rows. The lower half contains three rows.

Total output rows:

`2 * 4 - 1 = 7`

## Phase 1: Expanding Upper Half

### Row 1

- Spaces: `4 - 1 = 3`
- Stars: `2 * 1 - 1 = 1`

```text
   *
```

### Row 2

- Spaces: `4 - 2 = 2`
- Stars: `2 * 2 - 1 = 3`

```text
  ***
```

### Row 3

- Spaces: `4 - 3 = 1`
- Stars: `2 * 3 - 1 = 5`

```text
 *****
```

### Row 4 — Middle Row

- Spaces: `4 - 4 = 0`
- Stars: `2 * 4 - 1 = 7`

```text
*******
```

The upper half is now complete.

## Phase 2: Contracting Lower Half

The second loop starts at `row = 3`, not `row = 4`.

### Row 3

- Spaces: `4 - 3 = 1`
- Stars: `2 * 3 - 1 = 5`

```text
 *****
```

### Row 2

- Spaces: `4 - 2 = 2`
- Stars: `2 * 2 - 1 = 3`

```text
  ***
```

### Row 1

- Spaces: `4 - 1 = 3`
- Stars: `2 * 1 - 1 = 1`

```text
   *
```

## Final Output

```text
   *
  ***
 *****
*******
 *****
  ***
   *
```

## Outer-Loop Summary

| Phase | Row values visited | Number of rows |
|---|---|---:|
| Expanding | 1, 2, 3, 4 | 4 |
| Contracting | 3, 2, 1 | 3 |
| Total | — | 7 |

## Why the Middle Row Appears Once

The first loop includes row 4. The second loop begins at row 3.

Therefore, the widest row is printed only once.

## Smallest-Input Dry Run

Input:

```text
1
```

Upper phase:

- Row 1 prints one asterisk.

Lower phase:

- Starts at row 0.
- The loop condition `row >= 1` is false.
- No lower row is printed.

Output:

```text
*
```
