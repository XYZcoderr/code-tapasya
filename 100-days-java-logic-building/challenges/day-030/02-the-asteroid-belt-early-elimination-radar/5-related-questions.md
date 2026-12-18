# Related Questions and Interview Follow-ups

## 1. Why can multiples of two and three be skipped?

Every integer greater than one divisible by two or three is composite, except two and three themselves.

## 2. Why preserve 2 and 3?

They are prime even though each is divisible by itself.

## 3. Does surviving the filter prove primality?

No. Twenty-five, thirty-five, and forty-nine survive but are composite.

## 4. Does the filter change the answer?

No. It removes only candidates that cannot be prime and preserves 2 and 3.

## 5. Does it improve worst-case complexity?

Not necessarily. Worst-case remains O(W√R), though practical work can decrease.

## 6. What is early elimination?

Apply cheap necessary conditions before expensive exact checks.

## 7. How is this related to a sieve?

Both use small-prime divisibility to eliminate composites. A sieve marks many numbers together.

## 8. Could more small primes be used?

Yes, provided prime values themselves are preserved and no valid candidate is removed.

## 9. Why retain the perfect-number predicate?

It is part of the explicit three-condition contract and reinforces independent predicate reasoning.

## 10. How would many queries be supported?

Use a sieve for primality and preprocessing or prefix counts when the query structure permits it.

