package TUF_Commit45.Day_01;

// BRUTE FORCE: TC: O(N^2), SC: O(1)
        // int max = Integer.MIN_VALUE;
        // for(int i = 0; i < nums.length-1; i++){
        //     int sum = 0;
        //     for(int j = i; j < nums.length; j++){
        //         sum += nums[j];
        //         max = Math.max(sum, max);
        //     }
        // }
        // return max;

// OPTIMIZED: TC: O(N), SC: O(1)
public class KadaneAlgorithm {
    public int maxSubArray(int[] nums) {
        if(nums.length == 1) return nums[0];
        int sum = nums[0];
        int max = nums[0];
        for(int i = 1; i < nums.length; i++){
            sum = Math.max(nums[i], nums[i]+sum);
            max = Math.max(max, sum);
        }
        return max;
    }
}
