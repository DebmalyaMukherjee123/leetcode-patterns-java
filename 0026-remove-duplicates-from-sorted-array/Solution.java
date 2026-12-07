/**
 * LeetCode 26: Remove Duplicates from Sorted Array
 * Approach: Two Pointers (Slow and Fast Pointer)
 *
 * Time Complexity:  O(n), where n is the length of nums.
 * Space Complexity: O(1), modified in-place with constant extra space.
 */
class Solution {

    /**
     * Removes duplicates from a sorted integer array in-place so each unique
     * element appears once in the first k positions.
     *
     * @param nums a sorted integer array in non-decreasing order
     * @return k, the number of unique elements in nums
     */
    public int removeDuplicates(int[] nums) {
        // i tracks the last confirmed unique element; j scans ahead
        int i = 0, j = i + 1;

        while (j < nums.length) {
            // When a new distinct element is found, write it after index i
            if (nums[i] != nums[j]) {
                nums[i + 1] = nums[j];
                i++;
            }
            // Always advance the fast pointer to inspect the next element
            j++;
        }

        // Convert 0-based index of the last unique element to total count
        return i + 1;
    }
}
