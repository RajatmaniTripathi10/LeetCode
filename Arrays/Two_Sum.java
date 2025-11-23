/*
📌 Problem: Two Sum

Given an array of integers nums and an integer target,
return indices of the two numbers such that they add up to target.

🔹 Rules:
- You may assume that each input would have exactly one solution.
- You may not use the same element twice.
- You can return the answer in any order.

🔸 Example:
Input: nums = [2,7,11,15], target = 9
Output: [0,1]

*/



package Arrays;

import java.util.*;

class Solution {
    public int[] twoSum(int[] nums, int target) {
        Map<Integer, Integer> map = new HashMap<>();
        for(int i =0;i<nums.length;i++){
            int Complement=target-nums[i];
            if(map.containsKey(Complement)){
                return new int[] {map.get(Complement),i};
            }
            else{
                map.put(nums[i],i);
            }
        }
        return new int[] {};
    }
    
    public static void main(String[] args) {
        Solution s = new Solution();
        int[] nums = {2,7,11,15};
        int target = 9;
        System.out.println(Arrays.toString(s.twoSum(nums, target)));
    }

    public char[] findMedianSortedArrays(int[] nums1, int[] nums2) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'findMedianSortedArrays'");
    }
}
