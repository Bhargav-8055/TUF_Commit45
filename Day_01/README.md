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


## 2. Majority SubArray Sum

### Problem Statement:
Given an integer array nums, find the subarray with the largest sum and return the sum of the elements present in that subarray.
A subarray is a contiguous non-empty sequence of elements within an array.

### Example 1:
Input: nums = [2, 3, 5, -2, 7, -4]
Output: 15
Explanation:
The subarray from index 0 to index 4 has the largest sum = 15

### Example 2:
Input: nums = [-2, -3, -7, -2, -10, -4]
Output: -2
Explanation:
The element on index 0 or index 3 make up the largest sum when taken as a subarray

| Approach | Time Complexity | Space Complexity |
|---|---|---|
| Brute Force | O(N²) | O(1) |
| Kadane Algorithm | O(N) | O(1) |