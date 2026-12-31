# Module 3 - Prefix Sums and Hashing

## Objective
Detect consecutive UPI transactions whose total amount
matches a specified suspicious target.

## CO3 Mapping
- Arrays
- Brute-force approach
- Prefix sums
- HashMap lookups
- Time-space trade-offs
- Complexity analysis

## Complexity Comparison

| Approach | Time Complexity | Auxiliary Space |
|----------|-----------------|-----------------|
| Brute Force | O(n^2) | O(1) |
| Prefix Sum + HashMap | O(n) average | O(n) |

## Brute Force
Checks every contiguous subarray using nested loops.

## Optimized Approach
Maintains cumulative sums and their frequencies in a HashMap
to efficiently count transaction sequences matching the target.

## Testing
Both algorithms are verified using seven test cases,
including empty arrays, negative values and zero amounts.

## Limitation
Matching transaction totals indicate potentially suspicious
patterns and are not proof of fraud.

## Dataset Results

| Metric | Brute Force | Prefix Sum + HashMap |
|--------|-------------|----------------------|
| Transactions | 100 | 100 |
| Target Amount | Rs. 2000 | Rs. 2000 |
| Matching Sequences | 2 | 2 |
| Iteration Count | 5050 | 100 |
| Execution Time | 157000 ns | 282100 ns |

Both algorithms produced identical results.
HashMap overhead may increase execution time for small datasets,
but the optimized approach has better asymptotic complexity.

## Execution Commands

Compile:
javac m3-prefix-sums/*.java

Run sample:
java -cp m3-prefix-sums Main

Run tests:
java -cp m3-prefix-sums Tests

Run CSV dataset:
java -cp m3-prefix-sums Main csv 2000

The CSV transactions are evaluated in their stored row order.
