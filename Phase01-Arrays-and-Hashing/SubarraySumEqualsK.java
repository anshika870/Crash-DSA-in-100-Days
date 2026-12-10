
import java.util.HashMap;
import java.util.Map;

/*
 * Problem: Subarray Sum Equals K
 *
 * Given an array of integers nums and an integer k,
 * return the total number of continuous subarrays
 * whose sum equals k.
 *
 * Example 1:
 * Input: nums = [1, 2, 3], k = 3
 * Output: 2
 *
 * Explanation:
 * The subarrays are [1, 2] and [3].
 *
 * Example 2:
 * Input: nums = [1, 1, 1], k = 2
 * Output: 2
 *
 * Explanation:
 * The subarrays are [1, 1] and [1, 1].
 *
 * Important:
 * - A subarray must be continuous.
 * - The array can contain negative numbers and zeros.
 * - We need to count all valid subarrays, not return
 *   their indices.
 *
 * =====================================================
 * APPROACH 1: BRUTE FORCE
 * =====================================================
 *
 * Intuition:
 * Generate every possible subarray and calculate its sum.
 * Whenever the sum equals k, increment the count.
 *
 * Time Complexity: O(n^2)
 * Space Complexity: O(1)
 *
 * =====================================================
 * APPROACH 2: PREFIX SUM + HASHMAP
 * =====================================================
 *
 * Intuition:
 * Maintain a running prefix sum.
 *
 * If:
 * prefixSum - previousPrefixSum = k
 *
 * Then:
 * previousPrefixSum = prefixSum - k
 *
 * We store the frequency of every prefix sum in a HashMap.
 *
 * For each element:
 * 1. Update the prefix sum.
 * 2. Calculate prefixSum - k.
 * 3. Check whether this value exists in the HashMap.
 * 4. Add its frequency to the count.
 * 5. Store the current prefix sum frequency.
 *
 * Initial condition:
 * map.put(0, 1)
 *
 * This handles subarrays starting from index 0.
 *
 * Time Complexity: O(n) average
 * Space Complexity: O(n)
 *
 * =====================================================
 * APPROACH 3: SLIDING WINDOW
 * =====================================================
 *
 * A standard sliding window approach works when all
 * array elements are non-negative.
 *
 * It does NOT work correctly for general arrays containing
 * negative numbers.
 *
 * The prefix sum + HashMap approach is the optimal
 * general solution for this problem.
 */

public class SubarraySumEqualsK {

    // APPROACH 1: BRUTE FORCE

    public static int subarraySumBrute(int[] nums, int k) {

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

    // APPROACH 2: PREFIX SUM + HASHMAP (OPTIMAL)

    public static int subarraySum(int[] nums, int k) {

        Map<Integer, Integer> map = new HashMap<>();

        // Handles subarrays starting from index 0
        map.put(0, 1);

        int prefixSum = 0;
        int count = 0;

        for (int num : nums) {

            // Update running prefix sum
            prefixSum += num;

            // Find the prefix sum needed
            int remaining = prefixSum - k;

            // Add frequency of the required prefix sum
            if (map.containsKey(remaining)) {
                count += map.get(remaining);
            }

            // Store or update current prefix sum frequency
            map.put(
                prefixSum,
                map.getOrDefault(prefixSum, 0) + 1
            );
        }

        return count;
    }

    // MAIN METHOD

    public static void main(String[] args) {

        int[] nums = {1, 2, 3};
        int k = 3;

        System.out.println("Brute Force Output: "
                + subarraySumBrute(nums, k));

        System.out.println("Optimal Output: "
                + subarraySum(nums, k));
    }
}

/*
 * =====================================================
 * DRY RUN: PREFIX SUM + HASHMAP
 * =====================================================
 *
 * Input:
 * nums = [1, 2, 3]
 * k = 3
 *
 * Initial:
 * prefixSum = 0
 * count = 0
 * map = {0=1}
 *
 * Iteration 1:
 * num = 1
 * prefixSum = 1
 * remaining = 1 - 3 = -2
 * -2 not found in map
 * map = {0=1, 1=1}
 * count = 0
 *
 * Iteration 2:
 * num = 2
 * prefixSum = 3
 * remaining = 3 - 3 = 0
 * 0 found in map with frequency 1
 * count = 1
 * map = {0=1, 1=1, 3=1}
 *
 * Iteration 3:
 * num = 3
 * prefixSum = 6
 * remaining = 6 - 3 = 3
 * 3 found in map with frequency 1
 * count = 2
 * map = {0=1, 1=1, 3=1, 6=1}
 *
 * Final Output: 2
 *
 * =====================================================
 * COMPLEXITY COMPARISON
 * =====================================================
 *
 * Approach              Time          Space
 * -----------------------------------------------------
 * Brute Force           O(n^2)        O(1)
 * Prefix Sum + HashMap  O(n) average  O(n)
 *
 * =====================================================
 * KEY INTERVIEW TAKEAWAYS
 * =====================================================
 *
 * 1. Recognize when a problem involves continuous subarrays.
 * 2. Prefix sum helps calculate subarray sums efficiently.
 * 3. HashMap stores prefix sum frequencies.
 * 4. Use prefixSum - k to find the required previous sum.
 * 5. Initialize the HashMap with (0, 1).
 * 6. Update the count before storing the current prefix sum.
 * 7. Prefix Sum + HashMap handles positive, negative
 *    and zero values.
 */
