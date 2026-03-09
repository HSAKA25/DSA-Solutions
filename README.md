# DSA Solutions in Java

A comprehensive collection of **42 Data Structures & Algorithms** problems solved in Java, organized by category.

## 📂 Structure

```
DSA_Solutions/
├── 01_Number_System/     (Q1 - Q7)
├── 02_Array_Based/       (Q8 - Q25)
├── 03_String_Based/      (Q26 - Q38)
└── 04_Linked_List/       (Q39 - Q42)
```

## 📝 Problem List

### Number System (Q1–Q7)
| # | Problem | Approach | Time |
|---|---------|----------|------|
| 1 | Prime Number Check | Trial division up to √n | O(√n) |
| 2 | Pythagorean Triplets | Brute force with sqrt check | O(n²) |
| 3 | Max Marks per Semester | Linear scan per semester | O(n×m) |
| 4 | Equation Solver (a+b)³ | Algebraic simplification | O(1) |
| 5 | Dealership Tyres | Simple formula | O(n) |
| 6 | Minimum Discount Product | Linear scan | O(n) |
| 7 | Find Factors | Divisibility check | O(n) |

### Array-Based (Q8–Q25)
| # | Problem | Approach | Time |
|---|---------|----------|------|
| 8 | Matrix Rotation 90° | Transpose + Reverse rows | O(n²) |
| 9 | Binary Search | Divide and conquer | O(log n) |
| 10 | Frequency Count | LinkedHashMap | O(n) |
| 11 | Spiral Matrix Traversal | Four-boundary shrinking | O(m×n) |
| 12 | Second Smallest/Largest | Single pass tracking | O(n) |
| 13 | Merge Intervals | Sort + merge | O(n log n) |
| 14 | Matrix Identity Check | Element-wise comparison | O(m×n) |
| 15 | Reverse Array | Two-pointer swap | O(n) |
| 16 | Kth Largest Element | Min-Heap of size k | O(n log k) |
| 17 | Missing Number | Sum formula / XOR | O(n) |
| 18 | Find Duplicate | Floyd's Cycle Detection | O(n) |
| 19 | Merge Sorted Arrays | Three-pointer from end | O(m+n) |
| 20 | Rotate Array | Triple reverse | O(n) |
| 21 | Max Product Subarray | Track min & max product | O(n) |
| 22 | Count Pairs with Sum | HashMap complement | O(n) |
| 23 | Move Zeros to End | Two-pointer | O(n) |
| 24 | Majority Element | Boyer-Moore Voting | O(n) |
| 25 | Array Intersection | HashSet | O(m+n) |

### String-Based (Q26–Q38)
| # | Problem | Approach | Time |
|---|---------|----------|------|
| 26 | Move Hash to Front | Count + rebuild | O(n) |
| 27 | Month to Season | Switch-case | O(1) |
| 28 | Counting Valleys | Altitude tracking | O(n) |
| 29 | Run Length Encoding | Consecutive count | O(n) |
| 30 | Reverse String | Two-pointer | O(n) |
| 31 | Valid Anagram | Frequency array | O(n) |
| 32 | First Unique Char (index) | Frequency array | O(n) |
| 33 | First Non-Repeated Char | LinkedHashMap | O(n) |
| 34 | Palindrome Check | Two-pointer | O(n) |
| 35 | Longest Palindromic Substring | Expand around center | O(n²) |
| 36 | Longest Common Prefix | Horizontal scanning | O(S) |
| 37 | String Rotation Check | Concatenation trick (s+s) | O(n) |
| 38 | Longest Substring No Repeat | Sliding window + HashSet | O(n) |

### Linked List (Q39–Q42)
| # | Problem | Approach | Time |
|---|---------|----------|------|
| 39 | Reverse Linked List | Iterative pointer reversal | O(n) |
| 40 | Detect Loop | Floyd's Tortoise & Hare | O(n) |
| 41 | Find Middle Node | Slow & Fast pointer | O(n) |
| 42 | Merge Two Sorted Lists | Dummy node + comparison | O(m+n) |

## 🚀 How to Run

```bash
cd DSA_Solutions/01_Number_System
javac Q1_PrimeCheck.java
java Q1_PrimeCheck
```

## 👤 Author
**Akash** — DIT Student, Shri Ramswaroop Memorial University

---
*Solved during Holi Break 2026*
