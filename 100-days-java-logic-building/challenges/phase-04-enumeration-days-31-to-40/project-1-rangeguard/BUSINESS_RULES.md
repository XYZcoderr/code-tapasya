# Business Rules

| Rule | Meaning | Code-level predicate |
|---|---|---|
| BR-01 | Both endpoints belong to the search interval. | Loop while `x <= R`. |
| BR-02 | The divisor must be positive. | `K > 0`. |
| BR-03 | A candidate must be divisible by K. | `x % K == 0`. |
| BR-04 | Even candidates are rejected. | `x % 2 != 0`. |
| BR-05 | Multiples of three are rejected. | `x % 3 != 0`. |
| BR-06 | Results are emitted in ascending order. | Scan from L to R. |
| BR-07 | Empty result sets have an explicit message. | Track whether any candidate was printed. |

The three mathematical predicates are combined with logical AND. A candidate is accepted only when every required predicate is true.
