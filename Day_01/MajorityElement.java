package TUF_Commit45.Day_01;
import java.util.*;

// BRUTE FORCE: TC: O(N^2) and SC: O(1)
//         for(int i = 0; i < n; i++){
//              int count = 0, number = nums[i];
//              for(int j = 0; j < n; j++){
//                    if(number == nums[i]){
//                        count++;
//                    }
//                }

//                if(count > n/2){
//                    return number;
//                }
//         }
//         return -1;

// HASHMAP: TC: O(N) and SC: O(N) --> Store frequencies in hashmap and return the one which freq > n/2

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