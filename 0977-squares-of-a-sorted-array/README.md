# 977. Squares of a Sorted Array

| Attribute | Details |
| :--- | :--- |
| Platform | [LeetCode #977](https://leetcode.com/problems/squares-of-a-sorted-array/) |
| Difficulty | Easy |
| Topics | Array, Two Pointers, Sorting |
| Time Complexity | O(n log n) |
| Space Complexity | O(n) |

---

## Problem Statement

Given an integer array nums sorted in non-decreasing order, return an array of the squares of each number sorted in non-decreasing order.

### Constraints
- 1 <= nums.length <= 10,000
- -10,000 <= nums[i] <= 10,000
- nums is sorted in non-decreasing order.

---

## Intuition

Although the input array is sorted, squaring negative numbers produces positive values that can disrupt the original sorted order. Squaring every element into a result array and sorting it guarantees the output is in non-decreasing order.

---

## Approach: Square and Sort

1. Create an integer array square of size nums.length to hold the squared values.
2. Traverse nums from index 0 to nums.length - 1 and assign square[i] = nums[i] * nums[i].
3. Sort square in non-decreasing order using Arrays.sort(square).
4. Return square.

### Dry Run

Input: nums = [-4, -1, 0, 3, 10]

| Phase | Array State |
| :--- | :--- |
| Original Input | [-4, -1, 0, 3, 10] |
| After Squaring Loop | [16, 1, 0, 9, 100] |
| After Arrays.sort(square) | [0, 1, 9, 16, 100] |

Output: [0, 1, 9, 16, 100]

---

## Complexity Analysis

- Time Complexity: O(n log n) — Squaring all n elements takes O(n) time, and sorting the array with Arrays.sort takes O(n log n) time, giving O(n log n) overall.
- Space Complexity: O(n) — An array of size n is allocated for the output, plus O(log n) recursion stack space used by Java's Dual-Pivot Quicksort in Arrays.sort.

---

