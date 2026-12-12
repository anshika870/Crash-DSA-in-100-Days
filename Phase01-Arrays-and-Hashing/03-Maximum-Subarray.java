
/*
 * Problem: Maximum Subarray
 * LeetCode: 53
 *
 * Approach 1: Brute Force
 * Time Complexity: O(n^2)
 * Space Complexity: O(1)
 *
 * Approach 2: Kadane's Algorithm
 * Time Complexity: O(n)
 * Space Complexity: O(1)
 */

class Solution {

    // Approach 1: Brute Force
    public int maxSubArrayBrute(int[] nums) {
        int maxSum = Integer.MIN_VALUE;

        for (int i = 0; i < nums.length; i++) {
            int sum = 0;

            for (int j = i; j < nums.length; j++) {
                sum += nums[j];
                maxSum = Math.max(maxSum, sum);
            }
        }

        return maxSum;
    }

    // Approach 2: Optimal - Kadane's Algorithm
    public int maxSubArray(int[] nums) {
        int currentSum = nums[0];
        int maxSum = nums[0];

        for (int i = 1; i < nums.length; i++) {
            currentSum = Math.max(nums[i], currentSum + nums[i]);
            maxSum = Math.max(maxSum, currentSum);
        }

        return maxSum;
    }
}
