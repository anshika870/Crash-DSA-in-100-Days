
/*
 * Problem: Longest Consecutive Sequence
 * LeetCode: 128
 * Difficulty: Medium
 * Topics: Arrays, HashSet, Hashing
 *
 * Problem Statement:
 * Given an unsorted array of integers nums,
 * find the length of the longest consecutive
 * elements sequence.
 *
 * The solution must run in O(n) time.
 *
 * Example:
 * Input:  [100, 4, 200, 1, 3, 2]
 * Output: 4
 *
 * Explanation:
 * The longest consecutive sequence is [1, 2, 3, 4].
 */

// Approach 1: Brute Force
// Check consecutive numbers by searching the array.

class Solution {

    public int longestConsecutiveBrute(int[] nums) {

        int longest = 0;

        for (int num : nums) {

            int currentNum = num;
            int count = 1;

            while (contains(nums, currentNum + 1)) {

                currentNum++;
                count++;
            }

            longest = Math.max(longest, count);
        }

        return longest;
    }

    // Helper method to search an element.
    private boolean contains(int[] nums, int target) {

        for (int num : nums) {

            if (num == target) {
                return true;
            }
        }

        return false;
    }

    /*
     * Time Complexity: O(n^2)
     * Space Complexity: O(1)
     */

    // Approach 2: Optimal
    // Using HashSet

    public int longestConsecutive(int[] nums) {

        java.util.HashSet<Integer> set =
                new java.util.HashSet<>();

        // Store all numbers in HashSet.
        for (int num : nums) {
            set.add(num);
        }

        int longest = 0;

        // Check every number.
        for (int num : set) {

            // Start only if it is the beginning
            // of a consecutive sequence.
            if (!set.contains(num - 1)) {

                int currentNum = num;
                int count = 1;

                // Count consecutive numbers.
                while (set.contains(currentNum + 1)) {

                    currentNum++;
                    count++;
                }

                longest = Math.max(longest, count);
            }
        }

        return longest;
    }

    /*
     * Time Complexity: O(n) average
     * Space Complexity: O(n)
     */

    // Main method for testing.
    public static void main(String[] args) {

        Solution solution = new Solution();

        int[] nums = {100, 4, 200, 1, 3, 2};

        System.out.println(
                "Brute Force: " +
                solution.longestConsecutiveBrute(nums)
        );

        System.out.println(
                "Optimal: " +
                solution.longestConsecutive(nums)
        );
    }
}

/*
 * KEY LEARNING:
 *
 * HashSet stores unique elements and provides
 * average O(1) lookup.
 *
 * Important condition:
 *
 * if (!set.contains(num - 1))
 *
 * This identifies the starting element of a sequence.
 *
 * We only count sequences from their starting elements
 * instead of checking every number repeatedly.
 */
