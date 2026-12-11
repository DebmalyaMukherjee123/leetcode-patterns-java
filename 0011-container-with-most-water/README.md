# 11. Container With Most Water

| Attribute | Details |
| :--- | :--- |
| Platform | [LeetCode #11](https://leetcode.com/problems/container-with-most-water/) |
| Difficulty | Medium |
| Topics | Array, Two Pointers, Greedy |
| Time Complexity | O(n) |
| Space Complexity | O(1) |

---

## Problem Statement

You are given an integer array height of length n. There are n vertical lines drawn such that the two endpoints of the ith line are (i, 0) and (i, height[i]).

Find two lines that together with the x-axis form a container, such that the container contains the most water. Return the maximum amount of water a container can store. You may not slant the container.

### Constraints
- n == height.length
- 2 <= n <= 100,000
- 0 <= height[i] <= 10,000

---

## Intuition

The area between two lines at indices i and j equals width multiplied by the shorter line's height: (j - i) x min(height[i], height[j]). Starting from the two outermost lines gives the maximum width. Every inward move shrinks the width, so the only way to potentially increase the area is to move the pointer pointing to the shorter line in hopes of finding a taller boundary.

---

## Approach: Two Pointers (Opposite Ends)

1. Set pointer i = 0 (left end), pointer j = n - 1 (right end), and area = 0.
2. While i < j:
   - Calculate the current container area as (j - i) x min(height[i], height[j]) and update area if it is larger.
   - If height[i] < height[j], increment i to look for a taller left line.
   - Otherwise, decrement j to look for a taller right line.
3. Return area once the pointers meet.

### Dry Run

Input: height = [1, 8, 6, 2, 5, 4, 8, 3, 7]

| Step | i | j | height[i] | height[j] | Width (j - i) | Current Area | Max Area | Pointer Move |
| :---: | :---: | :---: | :---: | :---: | :---: | :---: | :---: | :--- |
| 1 | 0 | 8 | 1 | 7 | 8 | 8 | 8 | height[i] < height[j] -> i++ |
| 2 | 1 | 8 | 8 | 7 | 7 | 49 | 49 | height[i] >= height[j] -> j-- |
| 3 | 1 | 7 | 8 | 3 | 6 | 18 | 49 | height[i] >= height[j] -> j-- |
| 4 | 1 | 6 | 8 | 8 | 5 | 40 | 49 | height[i] >= height[j] -> j-- |
| 5 | 1 | 5 | 8 | 4 | 4 | 16 | 49 | height[i] >= height[j] -> j-- |
| 6 | 1 | 4 | 8 | 5 | 3 | 15 | 49 | height[i] >= height[j] -> j-- |
| 7 | 1 | 3 | 8 | 2 | 2 | 4 | 49 | height[i] >= height[j] -> j-- |
| 8 | 1 | 2 | 8 | 6 | 1 | 6 | 49 | height[i] >= height[j] -> j-- |
| End | 1 | 1 | - | - | - | - | 49 | Loop ends, return 49 |

Output: 49

---

## Complexity Analysis

- Time Complexity: O(n) — The two pointers start at opposite ends and move inward by 1 position per iteration, taking n - 1 steps of O(1) work each.
- Space Complexity: O(1) — Only constant extra space is used for integer variables (n, i, j, area).

---


}
```
