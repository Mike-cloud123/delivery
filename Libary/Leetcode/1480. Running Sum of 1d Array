class Solution {
    public int[] runningSum(int[] nums) {
        int []mass=new int [nums.length];
        int sum =0;
        mass[0]=nums[0];
        for (int i=1; i<nums.length; i++){
            for (int j=0; j<=i; j++){
                sum+=nums[j];
            }
            mass[i]=sum;
            sum=0;
        }
        return mass;
    }
}