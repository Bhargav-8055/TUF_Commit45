// Given an integer array nums of size n, return the majority element of the array.
// The majority element of an array is an element that appears more than n/2 times in the array. The array is guaranteed to have a majority element.

// Example 1:
// Input: nums = [7, 0, 0, 1, 7, 7, 2, 7, 7]
// Output: 7
// Explanation:
// The number 7 appears 5 times in the 9 sized array

// Example 2:
// Input: nums = [1, 1, 1, 2, 1, 2]
// Output: 1
// Explanation:
// The number 1 appears 4 times in the 6 sized array

// BRUTE FORCE: TC: O(N) and SC: O(N) --> Store frequencies in hashmap and return the one which freq > n/2
package TUF_Commit45.Day_01;
import java.util.*;


// class MajorityElement {
//     public int majorityElement(int[] nums) {
//         Map<Integer, Integer> m = new HashMap<>();
//         for(int i: nums){
//             m.put(i, m.getOrDefault(i,0)+1);
//         }

//         for(Map.Entry<Integer, Integer> entry: m.entrySet()){
//             if(entry.getValue() > nums.length/2){
//                 return entry.getKey();
//             }
//         }
//         return -1;
//     }
// }

// OPTIMIZED : TC: O(N) and SC: O(1) --> Boyer Moore's Algo --> if count = 0 assign candidate as that num
// then if candidate == num[i] count++ else count--; then check count of candidate > n/2 and return it
class Solution {
    public int majorityElement(int[] nums) {
        int candidate = -1;
        int count = 0;
        for(int i: nums){
            if(count == 0){
                candidate = i;
            }

            if(candidate == i){
                count++;
            }else{
                count--;
            }
        }
        count = 0;
        for(int i: nums){
            if(i == candidate){
                count++;
            }
        }

        if(count > nums.length/2){
            return candidate;
        }
        return -1;
    }
}