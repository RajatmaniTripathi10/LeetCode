/*
📌 Problem: Container With Most Water

You are given an integer array height of length n.
There are n vertical lines such that the two endpoints of the ith line
are (i, 0) and (i, height[i]).

Find two lines that together with the x-axis form a container,
such that the container can store the most water.

🔸 Example:
Input: height = [1,8,6,2,5,4,8,3,7]
Output: 49

*/


package Arrays;

class Container_With_Most_Water {
    public int maxArea(int[] height) {
        int left = 0;
        int right = height.length - 1;
        int maxArea=0;
        
        while(left<right){
            int widtqh=right-left;
            int minHeight=Math.min(height[left],height[right]);
            int currentArea=widtqh*minHeight;

            if(currentArea>maxArea){
                maxArea=currentArea;
            }
            if(height[left]<height[right]){
                left++;
            }
            else{
                right--;
            }
        }
        return maxArea;
    }

    public static void main(String[] args) {
        Container_With_Most_Water s = new Container_With_Most_Water();
        int[] height = {1,8,6,2,5,4,8,3,7};
        System.out.println(s.maxArea(height));
    }
}

