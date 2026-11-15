class Solution {
    public int[] getConcatenation(int[] nums) {
        int [] mass = new int [nums.length*2];
        for (int i=0, j=0; i<nums.length; i++){
            mass[j++]=nums[i];
        }
        for (int k=0, z=nums.length; k<nums.length; k++){
            mass[z++]=nums[k];
        }
        return mass;
    }
}