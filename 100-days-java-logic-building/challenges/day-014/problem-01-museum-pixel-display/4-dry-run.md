# Dry Run — The Museum's Pixel Display

## Example Input

```text
3
```

We need three rows, and every row must contain three asterisks.

## Loop Responsibilities

- Outer loop (`row`): chooses rows `1` through `3`.
- Inner loop (`column`): prints columns `1` through `3`.
- `System.out.println()`: moves to the next output line after one row is complete.

## Detailed Dry Run

| Outer row | Inner column | Action | Current output line |
|---:|---:|---|---|
| 1 | 1 | Print `*` | `*` |
| 1 | 2 | Print `*` | `**` |
| 1 | 3 | Print `*` | `***` |
| 1 | Finished | Print newline | Row 1 complete |
| 2 | 1 | Print `*` | `*` |
| 2 | 2 | Print `*` | `**` |
| 2 | 3 | Print `*` | `***` |
| 2 | Finished | Print newline | Row 2 complete |
| 3 | 1 | Print `*` | `*` |
| 3 | 2 | Print `*` | `**` |
| 3 | 3 | Print `*` | `***` |
| 3 | Finished | Print newline | Row 3 complete |

## Output Built Row by Row

After the first outer-loop iteration:

```text
***
```

After the second outer-loop iteration:

```text
***
***
```

After the third outer-loop iteration:

```text
***
***
***
```

## Count the Operations

- Outer-loop iterations: `3`
- Inner-loop iterations per row: `3`
- Total asterisks printed: `3 * 3 = 9`
- Newlines printed: `3`

The final output has three rows, and each row has three asterisks.

## Boundary Check: Smallest Input

Input:

```text
1
```

The outer loop executes once. The inner loop executes once. One asterisk is printed, followed by a newline.

Output:

```text
*
```

This confirms that the loop bounds correctly handle the smallest permitted input.
