class Solution {
    public int removeDuplicates(int[] nums) {
        int k=0;
        for (int i=0; i<nums.length; i++){
            int count=0;
            for (int j=0; j<i; j++){
                if (nums[i]==nums[j]){
                    count++;
                }
            }
            if (count==0){
                    nums[k++]=nums[i];
                }
        }
        return k;
    }
}