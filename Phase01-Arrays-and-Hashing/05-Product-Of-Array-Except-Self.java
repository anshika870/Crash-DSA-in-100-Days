
/*
 * Problem: Product of Array Except Self
 * LeetCode: 238
 * Difficulty: Medium
 * Topics: Arrays, Prefix Product, Suffix Product
 *
 * Problem Statement:
 * Given an integer array nums, return an array answer
 * where answer[i] is the product of all elements
 * except nums[i].
 *
 * Rules:
 * 1. Do not use division.
 * 2. Time complexity should be O(n).
 *
 * Example:
 * Input:  nums = [1, 2, 3, 4]
 * Output: [24, 12, 8, 6]
 */

import java.util.Arrays;

class Solution {

    // Approach 1: Brute Force
    // Multiply every element except the current element.

    public int[] productExceptSelfBrute(int[] nums) {

        int n = nums.length;
        int[] answer = new int[n];

        for (int i = 0; i < n; i++) {

            int product = 1;

            for (int j = 0; j < n; j++) {

                if (i != j) {
                    product *= nums[j];
                }
            }

            answer[i] = product;
        }

        return answer;
    }

    /*
     * Time Complexity: O(n^2)
     * Space Complexity: O(1) auxiliary space.
     * Output array is not counted.
     */

    // Approach 2: Optimal
    // Prefix Product + Suffix Product

    public int[] productExceptSelf(int[] nums) {

        int n = nums.length;
        int[] answer = new int[n];

        // Step 1: Store prefix products.
        int prefix = 1;

        for (int i = 0; i < n; i++) {

            answer[i] = prefix;

            prefix *= nums[i];
        }

        // Step 2: Multiply by suffix products.
        int suffix = 1;

        for (int i = n - 1; i >= 0; i--) {

            answer[i] *= suffix;

            suffix *= nums[i];
        }

        return answer;
    }

    /*
     * Time Complexity: O(n)
     * Space Complexity: O(1) auxiliary space.
     * Output array is not counted.
     */

    // Main method for testing
    public static void main(String[] args) {

        Solution solution = new Solution();

        int[] nums = {1, 2, 3, 4};

        int[] result = solution.productExceptSelf(nums);

        System.out.println(Arrays.toString(result));
    }
}

/*
 * KEY LEARNING:
 *
 * Prefix Product:
 * Product of all elements to the LEFT of current index.
 *
 * Suffix Product:
 * Product of all elements to the RIGHT of current index.
 *
 * Final Answer:
 * answer[i] = Prefix Product * Suffix Product
 *
 * We use two passes:
 * 1. Left to Right -> Calculate prefix products.
 * 2. Right to Left -> Multiply suffix products.
 *
 * No division required!
 * Also handles arrays containing zero.
 */
