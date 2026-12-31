# SafePay: UPI Fraud Monitor

## Project Information

- **Subject:** Data Structures and Algorithms 1 (26SC1203E)
- **Academic Year:** 2026–27
- **Project Batch:** 29
- **Faculty:** Dr. Nallabothu Shivakrishna
- **Department:** FED

## Team Members

| Name    | University ID | Branch  |
| ------- | ------------- | ------- |
| Sathvik | 2620090092    | CS & IT |
| Aryan   | 2620080033    | AI & DS |
| Lohith  | 2620030635    | CSE     |

## Project Abstract

SafePay: UPI Fraud Monitor is a Java-based system designed to identify suspicious Unified Payments Interface (UPI) transaction patterns using fundamental Data Structures and Algorithms.

The project identifies duplicate transactions, transfer combinations matching flagged amounts, consecutive transactions with exact-value totals, rapid spending bursts, transactions within specified time ranges and rolling maximum transaction amounts.

The system implements six DSA techniques, comparing brute-force and optimized approaches through Big-O analysis, operation counts, execution time and space complexity.

Synthetic transaction data is generated using a deterministic Linear Congruential Generator (LCG), ensuring reproducible datasets for testing and performance evaluation.

## DSA Modules

| Module | DSA Technique             | Application                                      | Target Complexity |
| ------ | ------------------------- | ------------------------------------------------ | ----------------- |
| M1     | Counting and Hashing       | Duplicate transaction detection                  | O(n)              |
| M2     | Recursion and Backtracking | Transfer combinations matching a flagged amount  | O(2^n)            |
| M3     | Prefix Sums and Hashing    | Consecutive transactions matching an exact amount | O(n)              |
| M4     | Sliding Window            | Shortest transaction burst reaching Rs. 50,000   | O(n)              |
| M5     | Binary Search             | Counting transactions within a time range        | O(log n)          |
| M6     | Monotonic Deque            | Rolling maximum transaction amount per account    | O(n)              |


## Project Structure

```
DSA1-T29-SafePay/
│
├── README.md
├── Abstract.docx
├── .gitignore
│
├── data/
│   ├── DataGenerator.java
│   └── transactions.csv
│
├── m1-hashing/
│   ├── M1Hashing.java
│   └── NOTES.md
│
├── m2-recursion/
│   ├── Backtracking.java
│   ├── BruteForce.java
│   ├── Main.java
│   ├── NOTES.md
│   └── Tests.java
│
├── m3-prefix-sums/
|   ├── BruteForce.java
│   ├── Main.java
│   ├── NOTES.md
│   ├── PrefixSumHashing..java
│   └── Tests.java
│
├── m4-sliding-window/
│
├── m5-binary-search/
│
├── m6-deque/
│
├── integration/
│
└── report/
```

## Technologies Used

- **Programming Language:** Java (Java 11 compatible)
- **Version Control:** Git
- **Repository Hosting:** GitHub
- **Data Generation:** Linear Congruential Generator (LCG)
- **Concepts:** Data Structures and Algorithms

## Implementation Approach

Each module follows these steps:

1. Problem identification.
2. Brute-force implementation.
3. Optimized implementation.
4. Automated test case execution.
5. Time and space complexity analysis.
6. Performance comparison using operation counts.
7. Documentation and integration.

## Project Progress

| Component                    | Status    |
| ---------------------------- | --------- |
| Project Abstract             | Completed |
| Data Generator               | Completed |
| M1 – Counting and Hashing    | Completed   |
| M2 – Recursion and Backtracking | Completed |
| M3 – Prefix Sums             | Completed   |
| M4 – Sliding Window          | Planned   |
| M5 – Binary Search           | Planned   |
| M6 – Monotonic Deque         | Planned   |
| Automated Testing            | Planned   |
| Performance Measurements     | Planned   |
| Integration                  | Planned   |
| Final Report                 | Planned   |

## Expected Outcome

The project aims to demonstrate how fundamental Data Structures and Algorithms can be applied to a real-world financial problem.

By comparing brute-force and optimized approaches, SafePay demonstrates how efficient algorithms can improve transaction monitoring, reduce computational costs and assist in identifying potentially suspicious financial activities.

The final system will integrate all six DSA modules into a unified program with reproducible datasets, automated tests and performance comparisons.

**Note:** SafePay is an educational prototype that uses synthetic transaction data and is not intended for actual banking or financial transactions.
