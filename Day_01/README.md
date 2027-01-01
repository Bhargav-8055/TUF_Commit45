## Day01 - Commit45 Challenge

## Problems Solved 
| No. | Problem | Solution |
|---|---|---|
| 1 | Majority Element | [Code](MajorityElement.java) |
| 2 | Maximum Subarray | [Code](KadaneAlgorithm.java) |
| 3 | Two Sum | [Code](TwoSum.java) |
| 4 | Problem 4 | [Code](Problem4.java) |
| 5 | Problem 5 | [Code](Problem5.java) |

## 1. Majority Element 1

### Problem statement
Given an integer array nums of size n, return the majority element of the array.
The majority element of an array is an element that appears more than n/2 times in the array. The array is guaranteed to have a majority element.

### Example 1:
Input: nums = [7, 0, 0, 1, 7, 7, 2, 7, 7]
Output: 7
Explanation:
The number 7 appears 5 times in the 9 sized array

### Example 2:
Input: nums = [1, 1, 1, 2, 1, 2]
Output: 1
Explanation:
The number 1 appears 4 times in the 6 sized array

| Approach | Time Complexity | Space Complexity |
|---|---|---|
| Brute Force | O(N²) | O(1) |
| HashMap | O(N) | O(N) |
| Boyer Moore | O(N) | O(1) |