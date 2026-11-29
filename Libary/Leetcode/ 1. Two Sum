class Solution {
    public int[] twoSum(int[] nums, int target) {
        Map <Integer, Integer> map = new HashMap<>();
        for (int i=0; i<nums.length; i++){
            int m = target-nums[i];
            if (map.containsKey(m)){
                return new int []{map.get(m), i};
            }
            else {
                map.put(nums[i],i);
            }
        }
        return new int[]{};
    }
}