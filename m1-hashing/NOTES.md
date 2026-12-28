# M1 - Duplicate Transaction Detection

## Objective

Detect repeated transaction IDs using brute force,
count arrays and hashing.

## Algorithms

- Brute Force: Compare each ID with preceding IDs.
- Count Array: Maintain frequencies using array indexes.
- HashMap: Maintain frequencies using transaction IDs as keys.

## Complexity

| Approach | Time | Space |
| --- | --- | --- |
| Brute Force | O(n^2) | O(1) |
| Count Array | O(n + R) | O(R) |
| HashMap | O(n) expected | O(n) |

R represents the range of transaction IDs.

## Correctness

Each transaction is checked against previously encountered
IDs. If the ID has already appeared, it is counted as a
repeat. Otherwise, it is counted as distinct.

## Performance Measurements

| Input Size | Brute Comparisons | Array Checks | HashMap Checks |
| --- | ---: | ---: | ---: |
| 100 | 4950 | 100 | 100 |
| 200 | 19900 | 200 | 200 |
| 400 | 79800 | 400 | 400 |
| 800 | 319600 | 800 | 800 |
| 1600 | 1279200 | 1600 | 1600 |

The experiment uses distinct consecutive transaction IDs.
The counters measure detection comparisons and item checks.

## Dataset Results

- Total transactions: 100
- Distinct transaction IDs: 100
- Repeated transaction IDs: 0
- Repeated payment details: 1
- Matching transactions: T001 and T006

## Testing

All automated tests and the official worked example passed.
The program compiled successfully using javac --release 11.
