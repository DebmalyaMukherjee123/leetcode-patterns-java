/**
 * LeetCode 977: Squares of a Sorted Array
 * Approach: Square and Sort
 *
 * Time Complexity:  O(n log n), where n is the length of nums.
 * Space Complexity: O(n) for the output array (O(log n) auxiliary sorting stack space).
 */
class Solution {

    /**
     * Returns a new array containing the squares of each number in nums,
     * sorted in non-decreasing order.
     *
     * @param nums a sorted integer array in non-decreasing order
     * @return a sorted array of the squared values
     */
    public int[] sortedSquares(int[] nums) {
        int[] square = new int[nums.length];

        int i = 0;

        // Square every element from the input array
        for (; i < nums.length; i++) {
            square[i] = nums[i] * nums[i];
        }

        // Sort the squared values in non-decreasing order
        Arrays.sort(square);
        return square;
    }
}
