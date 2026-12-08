# 02. Best Time to Buy and Sell Stock

**LeetCode:** [121. Best Time to Buy and Sell Stock](https://leetcode.com/problems/best-time-to-buy-and-sell-stock/)

**Difficulty:** Easy  
**Topic:** Arrays  
**Pattern:** Greedy / One Pass  
**Language:** Java

## Problem Statement
You are given an array `prices` where `prices[i]` represents the price of a stock on the ith day.

You want to maximize your profit by choosing one day to buy and a different day in the future to sell.

Return the maximum profit. If no profit is possible, return 0.

## Example

**Input:**
```java
prices = [7, 1, 5, 3, 6, 4]
```

**Output:**
```java
5
```

**Explanation:**
Buy at price 1 and sell at price 6.

Maximum Profit = 6 - 1 = 5.

---

## 1. Brute Force Approach

**Logic:**
- Pick every possible buying day.
- Check every future selling day.
- Calculate the profit.
- Update the maximum profit.

**Code:**
```java
class Solution {
    public int maxProfit(int[] prices) {

        int maxProfit = 0;

        for (int i = 0; i < prices.length; i++) {

            for (int j = i + 1; j < prices.length; j++) {

                int profit = prices[j] - prices[i];

                maxProfit = Math.max(maxProfit, profit);
            }
        }

        return maxProfit;
    }
}
```

**Complexity:**
- Time: O(n²)
- Space: O(1)

## 2. Optimal Approach (One Pass)

**Logic:**
- Maintain the minimum stock price seen so far.
- Calculate the profit if we sell at the current day's price.
- Update the maximum profit.
- Update the minimum price whenever a lower price is found.

**Code:**
```java
class Solution {
    public int maxProfit(int[] prices) {

        int minPrice = Integer.MAX_VALUE;
        int maxProfit = 0;

        for (int i = 0; i < prices.length; i++) {

            minPrice = Math.min(minPrice, prices[i]);

            int profit = prices[i] - minPrice;

            maxProfit = Math.max(maxProfit, profit);
        }

        return maxProfit;
    }
}
```

**Complexity:**
- Time: O(n)
- Space: O(1)

## Key Takeaway

Remember:

- `minPrice` → Lowest buying price so far.
- `profit` → Current selling price - minimum buying price.
- `maxProfit` → Maximum profit found so far.

**Pattern to remember:** Track the minimum value so far and calculate the best result at every step.

  
