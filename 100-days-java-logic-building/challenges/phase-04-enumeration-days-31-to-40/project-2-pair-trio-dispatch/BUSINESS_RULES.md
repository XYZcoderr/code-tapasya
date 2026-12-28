# Business Rules

| Rule | Meaning |
|---|---|
| BR-01 | A cargo unit is identified by its input index, not only its weight. |
| BR-02 | A unit cannot be paired with itself. |
| BR-03 | A triple must contain three distinct indices. |
| BR-04 | Pair indices are ordered `i < j`. |
| BR-05 | Triple indices are ordered `i < j < k`. |
| BR-06 | The sum must equal the target exactly. |
| BR-07 | Every valid index combination must be reported. |
| BR-08 | Duplicate weights at different indices remain distinct cargo units. |
| BR-09 | If there are no valid combinations, print an explicit message. |

Important: this is an index-combination problem. If two different cargo units both weigh 4, they are still separate units.
