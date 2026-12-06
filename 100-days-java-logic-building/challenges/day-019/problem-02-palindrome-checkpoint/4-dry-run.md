# Dry run — The Palindrome Checkpoint

## Example 1: Input `7337`

Save `original = 7337`.

| Step | Remaining value | Extracted digit | Reversed value |
|---:|---:|---:|---:|
| 1 | 733 | 7 | 7 |
| 2 | 73 | 3 | 73 |
| 3 | 7 | 3 | 733 |
| 4 | 0 | 7 | 7337 |

Compare `7337` with `7337`. Output: `YES`.

## Example 2: Input `7307`

Save `original = 7307`.

| Step | Remaining value | Extracted digit | Reversed value |
|---:|---:|---:|---:|
| 1 | 730 | 7 | 7 |
| 2 | 73 | 0 | 70 |
| 3 | 7 | 3 | 703 |
| 4 | 0 | 7 | 7037 |

Compare `7037` with `7307`. Output: `NO`.

## Example 3: Input `12021`

| Step | Remaining value | Extracted digit | Reversed value |
|---:|---:|---:|---:|
| 1 | 1202 | 1 | 1 |
| 2 | 120 | 2 | 12 |
| 3 | 12 | 0 | 120 |
| 4 | 1 | 2 | 1202 |
| 5 | 0 | 1 | 12021 |

The reversed value equals the original. Output: `YES`.

## Special cases

- Input `0`: no loop iteration; `0 == 0`, so output `YES`.
- Input `8`: reversed value is `8`, so output `YES`.
- Input `-121`: rejected immediately, so output `NO`.

## What to observe

- Preserve the original before changing the working value.
- The reverse is built in the opposite digit order.
- `long` prevents overflow during reversal.
- The negative-number rule is applied before the loop.
