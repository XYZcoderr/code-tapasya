# Complexity and Trade-offs

Let N be the number of cargo units.

| Mode | Candidate count | Time | Auxiliary space |
|---|---:|---:|---:|
| PAIR | N(N-1)/2 | O(N²) | O(1) |
| TRIO | N(N-1)(N-2)/6 | O(N³) | O(1) |

Printing K results requires `O(K)` total output work. The implementation streams results rather than storing all combinations.

The direct algorithm is simple and reliable for small N. For larger pair-search inputs, sorting plus two pointers is often preferable. For three-sum, sorting plus a fixed first value and two pointers can reduce the search from cubic to quadratic time, but duplicate-value and index-reporting rules require care.
