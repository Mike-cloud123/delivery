class Solution {
    public int[] buildArray(int[] nums) {
        int [] mass = new int [nums.length];
        for (int i=0; i<nums.length; i++){
            mass[i]=nums[nums[i]];
        }
        return mass;
    }
}