/*
📌 Problem: Median of Two Sorted Arrays

Given two sorted arrays nums1 and nums2 of size m and n respectively,
return the median of the two sorted arrays.

⚠️ Overall time complexity must be O(log(m + n)).

🔸 Example:
Input: nums1 = [1,3], nums2 = [2]
Output: 2.00000

*/


package Arrays;

class Median_of_Two_Sorted_Arrays {
    public double findMedianSortedArrays(int[] nums1, int[] nums2) {
        int m=nums1.length;
        int n=nums2.length;

        int [] merged=new int[m+n];

        int i=0;
        int j=0;
        int k=0;

        while(i<m && j<n){
            if(nums1[i]<nums2[j]){
                merged[k++]=nums1[i++];
            }
            else{
                merged[k++]=nums2[j++];
            }
        }
        while(i<m){
            merged[k++]=nums1[i++];
        }
        while(j<n){
            merged[k++]=nums2[j++];
        }
        if((m+n)%2==0){
            return (merged[(m+n)/2]+merged[(m+n)/2-1])/2.0;
        }
        else if((m+n)%2==1){
            return merged[(m+n)/2];
        }
        return 0.0;
    }

    public static void main(String[] args) {
        Median_of_Two_Sorted_Arrays s = new Median_of_Two_Sorted_Arrays();
        int[] nums1 = {1,3};
        int[] nums2 = {2};
        System.out.println(s.findMedianSortedArrays(nums1, nums2));
    }
}

