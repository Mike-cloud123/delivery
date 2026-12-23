class Solution {
    public int maxArea(int[] height) {
        int left=0;
        int right= height.length-1;
        int s=0;
        while (left<right){
            s= Math.max(s,(right-left)*Math.min(height[left], height[right]));
            if (height[left]<height[right]){
                left++;
            }
            else {right--;}
        }
        return s;
    }
}