# SafePay: UPI Fraud Monitor

## Team Members Names with ID Numbers:
1. 2620090092 - Sathvik
2. 2620080033 - Aryan
3. 2620030635 - Lohith
   
## Abstract:
SafePay: UPI Fraud Monitor is a Java-based system that helps banks, payment apps, and fraud-analysis teams detect suspicious Unified Payments Interface (UPI) transactions. It is designed to answer questions such as: Is this payment a duplicate? Has an account made an unusual number of transfers in a short time? Does money move in a circle between linked accounts? Which transactions carry the highest risk and should be reviewed first?

The project is built in six stages, and each problem is solved first by a brute-force method and then by an efficient one. Hashing supports duplicate-payment and blacklist checks. Recursion traces chains of linked transfers. A sliding window flags rapid, repeated transfers. A heap ranks the highest-risk transactions. Binary search retrieves transactions by time or amount from sorted records. Graph traversal detects circular money movement between accounts. A data generator creates realistic UPI datasets for testing, and the approaches are compared using Big-O analysis and measurements of execution time and memory usage.

The main objective of SafePay is to demonstrate how fundamental Data Structures and Algorithms can be applied to a real-world financial problem. By comparing brute-force and optimized approaches, the project highlights how efficient algorithms improve transaction monitoring, reduce processing time, and help identify potentially fraudulent activities. The system serves as an educational prototype for understanding fraud detection using Java and core DSA concepts.
