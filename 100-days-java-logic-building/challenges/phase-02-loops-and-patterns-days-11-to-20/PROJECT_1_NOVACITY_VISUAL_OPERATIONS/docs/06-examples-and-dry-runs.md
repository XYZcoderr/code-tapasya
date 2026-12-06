# 6. Examples and Dry Runs

## Rectangular grid: 3 rows, 5 columns
```text
*****
*****
*****
```
Outer loop: 3 iterations. Inner loop: 5 iterations per row. Total cells: 15.

## Checkerboard: 4 rows, 5 columns
```text
XOXOX
OXOXO
XOXOX
OXOXO
```
Coordinate (1,1) sums to 2, even, so it prints X. Moving one cell horizontally or vertically flips parity.

## Hollow square: N=5
```text
*****
*   *
*   *
*   *
*****
```
On row 3, columns 1 and 5 are boundary; columns 2, 3, and 4 are interior.

## Repeated-row ladder: N=4
```text
1
2 2
3 3 3
4 4 4 4
```

## Consecutive triangle: N=4
```text
1
2 3
4 5 6
7 8 9 10
```
The counter continues across rows: after row 3 it is 7.

## Pyramid: N=4
```text
   *
  ***
 *****
*******
```
Rows have (spaces, stars): (3,1), (2,3), (1,5), (0,7).

## Diamond: N=3
```text
  *
 ***
*****
 ***
  *
```
The upper half includes the middle row. The lower half starts at N-1.

## Divisible count: L=7, R=20, K=3
The matching values are 9, 12, 15, and 18. Output: 4.

## Dry-run table
For every iteration, record the row, column, condition result, printed value, and updated counter. This reveals off-by-one mistakes before code is run.
