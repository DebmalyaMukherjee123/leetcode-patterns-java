# LeetCode Solutions in Java

A continuously growing collection of Data Structures and Algorithms (DSA) solutions solved on LeetCode using Java. This repository serves as a personal engineering log, an algorithmic pattern reference, and an interview preparation handbook focused on writing clean, readable, and well-analyzed code.

---

## Purpose and Philosophy

Solving a problem to pass test cases is only the first step. This repository is built around four core principles:

- Pattern Recognition: Focusing on transferable algorithmic techniques rather than memorizing isolated solutions.
- Deep Understanding: Documenting the intuition and reasoning behind why an approach works before looking at the code.
- Complexity Awareness: Analyzing both time and space trade-offs for every implementation to build strong optimization instincts.
- Daily Consistency: Practicing problem-solving regularly and maintaining clean, structured documentation for every submission.

---

## Repository Structure

Every problem is organized into its own dedicated directory using a 4-digit zero-padded naming convention. Zero-padding ensures that all folders stay automatically sorted in ascending numerical order on GitHub regardless of how large the repository grows.

```text
.
├── XXXX-problem-title/
│   ├── Solution.java
│   └── README.md
├── YYYY-another-problem-title/
│   ├── Solution.java
│   └── README.md
└── README.md
```

### Naming Convention
- Folder Format: 4-digit problem number followed by the lowercase hyphen-separated problem title (for example, 0001-two-sum).
- Code File: Solution.java containing the accepted Java implementation.
- Documentation File: README.md containing the full breakdown and analysis of the problem.

---

## What Each Problem Folder Contains

Every problem folder is designed to be a self-contained study note so any solution can be reviewed quickly before an exam or technical interview:

1. Problem Metadata: Direct link to the LeetCode problem, difficulty level, associated topics, and final time and space complexity.
2. Problem Statement and Constraints: A concise summary of the task along with input size limits and edge-case boundaries.
3. Intuition: A plain-language explanation of the key observation that unlocks the solution.
4. Step-by-Step Approach: A structured walkthrough of the algorithm logic from initialization to return value.
5. Dry Run Table: A step-by-step trace of sample inputs showing how pointers, variables, and data structures change at every iteration.
6. Complexity Analysis: A clear justification of the Big-O time complexity and auxiliary space complexity.
7. Java Implementation: Clean, accepted Java source code ready for reference.

---

## Complexity Quick Reference

When evaluating solutions in this repository, the following Big-O growth rates are used as benchmarks against problem constraints:

| Complexity | Classification | Typical Use Cases |
| :--- | :--- | :--- |
| O(1) | Constant | Direct array indexing, hash map lookups, arithmetic formulas |
| O(log n) | Logarithmic | Binary search, balanced tree operations |
| O(n) | Linear | Single-pass traversals, two pointers, sliding window, linear hashing |
| O(n log n) | Linearithmic | Comparison-based sorting, divide-and-conquer, heap-based passes |
| O(n^2) | Quadratic | Nested loops, pairwise comparisons, basic 2D dynamic programming |
| O(2^n) | Exponential | Recursive subset generation, unmemoized branching |
| O(n!) | Factorial | Generating all permutations |

---

## Language and Environment

- Primary Language: Java
- Coding Style: Standard LeetCode Solution class structure using core Java Standard Library collections and utilities
- Platform: [LeetCode](https://leetcode.com/)

---

## How to Use This Repository

- Browse by Folder: Open any problem folder to view the rendered README.md notes immediately below the file list, or click Solution.java to read the source code.
- Review Before Interviews: Use the Intuition and Dry Run tables inside each folder to refresh core patterns without needing to re-read full problem essays.
- Track Evolution: Check the commit history to follow the daily progression of solved problems and optimizations over time.

---

## Disclaimer

All solutions in this repository are written for educational purposes, personal practice, and interview preparation. Problem descriptions belong to [LeetCode](https://leetcode.com/).
