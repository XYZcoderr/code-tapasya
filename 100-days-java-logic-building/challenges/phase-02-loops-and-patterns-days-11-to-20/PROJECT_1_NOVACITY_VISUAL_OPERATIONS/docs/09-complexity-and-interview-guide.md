# 9. Complexity and Interview Guide

Let R be rows, C be columns, and N be pattern height.

| Operation | Time | Auxiliary space |
|---|---:|---:|
| Grid | O(RC) | O(1) |
| Checkerboard | O(RC) | O(1) |
| Hollow square | O(N²) | O(1) |
| Number ladder | O(N²) | O(1) |
| Consecutive triangle | O(N²) | O(1) |
| Pyramid | O(N²) | O(1) |
| Diamond | O(N²) | O(1) |
| Range scan | O(R-L+1) | O(1) |

## Interview questions
1. Why do grids require nested loops? Two independent dimensions must be visited.
2. Why does row-plus-column parity alternate? Incrementing either coordinate flips parity.
3. How do you detect a hollow boundary? Compare the coordinate to its first and last valid positions.
4. Why keep the triangle counter outside the outer loop? The sequence continues across rows.
5. Why print the diamond middle row once? It is shared by both halves.
6. What causes range off-by-one errors? Excluding the upper endpoint accidentally.
7. Can patterns be derived rather than memorized? Yes; derive each cell from row, column, and a mathematical rule.

## Common mistakes
Swapped bounds, misplaced newline, inconsistent coordinate bases, duplicated diamond middle row, prematurely reset counter, and non-inclusive range conditions.
