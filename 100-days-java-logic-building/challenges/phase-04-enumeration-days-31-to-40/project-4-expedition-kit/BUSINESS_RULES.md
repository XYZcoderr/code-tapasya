# Business Rules

| Rule | Meaning |
|---|---|
| BR-01 | Every equipment item has a unique input index. |
| BR-02 | An item can be selected at most once. |
| BR-03 | A valid kit has total weight exactly T. |
| BR-04 | Every valid subset must be reported. |
| BR-05 | Each subset is represented by ascending indices. |
| BR-06 | Equal weights at different indices are separate items. |
| BR-07 | Positive weights allow safe overshoot pruning. |
| BR-08 | If current sum exceeds T, adding more items cannot restore feasibility. |
| BR-09 | If current sum plus all remaining weights is still below T, the branch cannot reach T. |

The positivity rule is essential to the pruning proof. If negative weights were allowed, a partial sum above the target could later decrease, so overshoot pruning would not be safe.
