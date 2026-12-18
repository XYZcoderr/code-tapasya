# Related Questions and Interview Follow-ups — The Ceramic Tile Cutting Optimizer

## 1. Why is the largest common divisor the largest possible tile side?

A valid tile side must divide both dimensions. The greatest common divisor is, by definition, the largest positive integer with that property.

## 2. Why do we divide each panel dimension by the GCD?

The quotient gives the number of tile lengths that fit exactly along that dimension.

## 3. Why does a GCD of 1 still produce a valid answer?

A tile side of one unit divides every positive integer dimension. It may be small, but it is the largest common integer divisor when the inputs are coprime.

## 4. Could a larger non-integer tile side work?

The problem explicitly restricts tile side lengths to positive integers. Without that requirement, the problem would need a different physical measurement model.

## 5. Why not use the brute-force common-divisor scan?

Scanning to min(A, B) is simple but can be too slow for large dimensions. Euclid's algorithm reduces the values using remainders.

## 6. Why is the remainder transformation valid?

A = qB + r means a number divides A and B exactly when it divides B and r. Thus the common divisors do not change.

## 7. What happens if A equals B?

The GCD is A, so each panel dimension contains exactly one tile length.

## 8. What if one input is a multiple of the other?

The GCD is the smaller input. The smaller dimension produces one tile length, and the larger dimension produces the quotient.

## 9. How could the workshop cut a full A by B rectangle into square tiles?

If A and B are the rectangle's side lengths, a square tile of side G produces (A / G) × (B / G) tiles. That product may require long arithmetic if constraints grow.

## 10. How does this prepare us for LCM?

The GCD is the shared factor needed for the identity gcd(A, B) × lcm(A, B) = A × B. Day 24 uses this identity to calculate the least common multiple safely.

