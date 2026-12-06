class Solution {
    public void moveZeroes(int[] nums) {
        int count=0;
        for (int i=0, s=0; i<nums.length; i++){
            if (nums[i]!=0){
                nums[s++]=nums[i];
            }
            if (nums[i]==0){
                count++;
            }

        }
        for (int s=nums.length-count; s<nums.length; s++){
            nums[s]=0;
        }
    }
}