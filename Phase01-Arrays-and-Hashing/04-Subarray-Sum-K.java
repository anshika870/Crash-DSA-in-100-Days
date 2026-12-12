
/*
 * Problem: Subarray Sum Equals K
 * LeetCode: 560
 * Difficulty: Medium
 * Topic: Arrays, HashMap, Prefix Sum
 *
 * Problem Statement:
 * Given an array of integers nums and an integer k,
 * return the total number of continuous subarrays
 * whose sum equals k.
 *
 * Example:
 * Input: nums = [1, 1, 1], k = 2
 * Output: 2
 *
 * Explanation:
 * The subarrays [1, 1] at indices 0-1
 * and [1, 1] at indices 1-2 have sum = 2.
 */

import java.util.HashMap;

class Solution {

    // Approach 1: Brute Force
    // Generate all possible subarrays and calculate their sum.

    public int subarraySumBrute(int[] nums, int k) {

        int count = 0;

        for (int i = 0; i < nums.length; i++) {

            int sum = 0;

            for (int j = i; j < nums.length; j++) {

                sum += nums[j];

                if (sum == k) {
                    count++;
                }
            }
        }

        return count;
    }

    /*
     * Time Complexity: O(n^2)
     * Space Complexity: O(1)
     */

    // Approach 2: Optimal
    // Prefix Sum + HashMap

    public int subarraySum(int[] nums, int k) {

        HashMap<Integer, Integer> map = new HashMap<>();

        // Prefix sum 0 occurs once initially.
        map.put(0, 1);

        int prefixSum = 0;
        int count = 0;

        for (int num : nums) {

            prefixSum += num;

            // Check whether a previous prefix sum
            // exists such that prefixSum - previousSum = k.
            int remaining = prefixSum - k;

            if (map.containsKey(remaining)) {
                count += map.get(remaining);
            }

            // Store the current prefix sum frequency.
            map.put(prefixSum,
                    map.getOrDefault(prefixSum, 0) + 1);
        }

        return count;
    }

    /*
     * Time Complexity: O(n)
     * Space Complexity: O(n)
     */

    // Main method for testing
    public static void main(String[] args) {

        Solution solution = new Solution();

        int[] nums = {1, 1, 1};
        int k = 2;

        System.out.println(
            "Brute Force: " +
            solution.subarraySumBrute(nums, k)
        );

        System.out.println(
            "Optimal: " +
            solution.subarraySum(nums, k)
        );
    }
}

/*
 * KEY LEARNING:
 *
 * Prefix Sum:
 * prefixSum = sum of elements from index 0 to current index.
 *
 * Formula:
 * Current Prefix Sum - Previous Prefix Sum = K
 *
 * Therefore:
 * Previous Prefix Sum = Current Prefix Sum - K
 *
 * HashMap stores:
 * Prefix Sum -> Frequency
 *
 * Important:
 * Initialize map with (0, 1) to handle subarrays
 * starting from index 0.
 */
