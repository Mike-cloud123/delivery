class Solution {
    public boolean containsDuplicate(int[] nums) {
        Set <Integer> set = new HashSet<>();
        for (int i=0; i<nums.length; i++){
            boolean a = set.add(nums[i]);
            if (a==false){
                return true;
            }
        }
        return false;
    }
}