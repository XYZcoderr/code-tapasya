# Related Questions and Interview Follow-ups — The Deep-Sea Reactor's Largest Prime Core

## 1. What is the difference between the largest factor and largest prime factor?

A factor may be composite. For example, 12 has largest proper divisor 6, but its largest prime factor is 3.

## 2. Why can the algorithm store only one answer variable?

The task asks for the maximum prime factor, not the full factorization. As factors are found in increasing order, the latest discovered prime factor is the largest so far.

## 3. Why must repeated factors be removed in an inner loop?

Removing every copy ensures the working remainder no longer contains the current prime factor before the algorithm advances.

## 4. Why is a candidate divisor prime when it divides the remainder?

Any smaller prime divisor would have been processed earlier and removed. A composite candidate therefore cannot be the first divisor found at its value.

## 5. Why is the final remainder prime when it is greater than one?

If it were composite, it would have a factor no greater than its square root. The loop would have reached and removed that factor.

## 6. Why is the leftover factor larger than all factors already removed?

The loop stops only after the candidate has passed the square-root boundary of the leftover. Any factor still present must be larger than the tested candidates.

## 7. What happens for a prime input?

No candidate divides it, so the remaining value stays equal to N and is returned as the largest prime factor.

## 8. Why is the time complexity O(√N)?

In the worst case, the input is prime and trial division checks candidates through its square root. Composite inputs often shrink the remainder sooner.

## 9. How can smallest-prime-factor precomputation help?

A smallest-prime-factor table allows repeated queries to be factorized by repeatedly dividing by a precomputed prime factor, avoiding a fresh square-root search for each query.

## 10. What is the Fundamental Theorem of Arithmetic's role here?

It guarantees that the prime factors form a unique multiset. The algorithm may discover them incrementally and still identify a well-defined largest prime factor.

