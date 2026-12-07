# 26. Remove Duplicates from Sorted Array

| Attribute | Details |
| :--- | :--- |
| Platform | [LeetCode #26](https://leetcode.com/problems/remove-duplicates-from-sorted-array/) |
| Difficulty | Easy |
| Topics | Array, Two Pointers |
| Time Complexity | O(n) |
| Space Complexity | O(1) |

---

## Problem Statement

Given an integer array nums sorted in non-decreasing order, remove the duplicates in-place such that each unique element appears only once. The relative order of the elements should be kept the same.

Return k, the number of unique elements in nums, where the first k elements hold the unique values in sorted order. Elements beyond index k - 1 do not matter.

### Constraints
- 1 <= nums.length <= 30,000
- -100 <= nums[i] <= 100
- nums is sorted in non-decreasing order.

---

## Intuition

Since nums is already sorted, all duplicates are adjacent. We can maintain a unique prefix at the start of the array and overwrite duplicates in-place in one linear pass without extra data structures.

---

## Approach: Two Pointers (Slow & Fast)

We use two pointers:
1. i (Slow Pointer): Marks the end of the deduplicated prefix (nums[0..i]).
2. j (Fast Pointer): Scans through the array from index 1 to nums.length - 1.

In each iteration while j < nums.length:
- If nums[i] != nums[j], we found a new unique value — copy nums[j] to nums[i + 1] and increment i.
- Increment j unconditionally at the end of the loop to move to the next element.

Return i + 1 once j reaches the end of the array.

### Dry Run

Input: nums = [1, 1, 2]

| Step | i | j | nums[i] != nums[j] | Action | Array State |
| :---: | :---: | :---: | :---: | :--- | :--- |
| 1 | 0 | 1 | 1 != 1 (false) | Skip if, then j++ | [1, 1, 2] |
| 2 | 0 | 2 | 1 != 2 (true) | nums[1] = 2, i++, then j++ | [1, 2, 2] |
| End | 1 | 3 | Loop terminates | Return i + 1 = 2 | [1, 2, _] |

---

## Complexity Analysis

- Time Complexity: O(n) — The fast pointer j visits each element from index 1 to n - 1 exactly once, doing O(1) work per step.
- Space Complexity: O(1) — The array is modified in-place using only two integer pointers (i and j).

---

