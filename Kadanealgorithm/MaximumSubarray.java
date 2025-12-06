package Kadanealgorithm;

/*
📌 Problem: Maximum Subarray  (Kadane’s algorithm)

Given an integer array nums, find the contiguous subarray (containing at least one number)
which has the largest sum and return its sum.

🔹 Example 1:
Input: nums = [-2,1,-3,4,-1,2,1,-5,4]
Output: 6
Explanation: The subarray [4,-1,2,1] has the largest sum 6.

🔹 Example 2:
Input: nums = [1]
Output: 1

🔹 Example 3:
Input: nums = [5,4,-1,7,8]
Output: 23

⚠️ Constraints:
1 <= nums.length <= 10^5
-10^4 <= nums[i] <= 10^4

Follow up:
If you have figured out the O(n) solution, try coding another solution
using the divide-and-conquer approach, which is more subtle.
*/

class MaximumSubarray {
    
    public int maxSubArray(int[] nums) {
        int curr_max=nums[0];
        int max_so_far=nums[0];

        for(int i =1;i<nums.length;i++){
            curr_max=Math.max(nums[i], curr_max+nums[i]);
            if(curr_max>max_so_far){
                max_so_far=curr_max;
            }
        }
        return max_so_far;
    }

    public static void main(String[] args) {
        MaximumSubarray s = new MaximumSubarray();
        
        int[] nums = {-2,1,-3,4,-1,2,1,-5,4};
        
        int result = s.maxSubArray(nums);

        System.out.println(result); 
        // Expected: 6
    }
}

