/**
 * LeetCode 11: Container With Most Water
 * Approach: Two Pointers (Opposite Ends)
 *
 * Time Complexity:  O(n), where n is the length of height.
 * Space Complexity: O(1), using only constant extra variables.
 */
class Solution {

    /**
     * Finds the maximum amount of water a container formed by two vertical
     * lines and the x-axis can store.
     *
     * @param height array where height[i] is the height of the vertical line at index i
     * @return the maximum possible container area
     */
    public int maxArea(int[] height) {
        int n = height.length;
        // Start with the widest possible container using two opposite-end pointers
        int i = 0, j = n - 1, area = 0;

        while (i < j) {
            // Update maximum area if the current container holds more water
            if (area < (j - i) * Math.min(height[i], height[j]))
                area = (j - i) * Math.min(height[i], height[j]);

            // Move the pointer at the shorter line inward to seek a taller boundary
            if (height[i] < height[j])
                i++;
            else
                j--;
        }

        return area;
    }
}
