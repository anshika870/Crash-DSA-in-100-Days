# 3Sum (LeetCode 15)

**Problem:** Given an integer array `nums`, return all unique triplets `[nums[i], nums[j], nums[k]]` such that:

- `i != j`, `i != k`, and `j != k`.
- `nums[i] + nums[j] + nums[k] == 0`.
- The solution must not contain duplicate triplets.

## Approach: Sorting + Two Pointers

1. Sort the array.
2. Iterate through the array and fix one element `nums[i]`.
3. Use two pointers:
   - `left = i + 1`
   - `right = nums.length - 1`
4. Calculate the sum of all three elements.
5. If sum is 0, add the triplet and skip duplicates.
6. If sum is less than 0, move `left` forward.
7. If sum is greater than 0, move `right` backward.

## Java Code

```java
import java.util.*;

class Solution {
    public List<List<Integer>> threeSum(int[] nums) {

        List<List<Integer>> result = new ArrayList<>();

        Arrays.sort(nums);

        for (int i = 0; i < nums.length - 2; i++) {

            // Skip duplicate first elements
            if (i > 0 && nums[i] == nums[i - 1]) {
                continue;
            }

            int left = i + 1;
            int right = nums.length - 1;

            while (left < right) {

                int sum = nums[i] + nums[left] + nums[right];

                if (sum == 0) {

                    result.add(Arrays.asList(
                        nums[i], nums[left], nums[right]
                    ));

                    left++;
                    right--;

                    // Skip duplicate left elements
                    while (left < right &&
                           nums[left] == nums[left - 1]) {
                        left++;
                    }

                    // Skip duplicate right elements
                    while (left < right &&
                           nums[right] == nums[right + 1]) {
                        right--;
                    }

                } else if (sum < 0) {
                    left++;
                } else {
                    right--;
                }
            }
        }

        return result;
    }
}
```

## Example

**Input:**
```java
nums = [-1, 0, 1, 2, -1, -4]
```

**Output:**
```java
[[-1, -1, 2], [-1, 0, 1]]
```

**Explanation:** Both triplets have a sum of zero. Duplicate triplets are not included.

## Complexity Analysis

| Complexity | Value | Reason |
|---|---|---|
| Time | O(n²) | Sorting + nested traversal |
| Space | O(1)* | Auxiliary space, excluding output |

*Sorting space depends on the implementation.*

## Key Concepts Learned

- Array Sorting
- Two Pointers
- Duplicate Handling
- ArrayList and Collections
- Optimizing Brute Force Solutions

**Pattern:** Sorting + Two Pointers is useful for problems involving pairs or triplets with a target sum.
