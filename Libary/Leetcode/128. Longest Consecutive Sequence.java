class Solution {
    public int longestConsecutive(int[] nums) {
        Set <Integer> set = new HashSet<>();
        for (int i=0; i<nums.length; i++){
            set.add(nums[i]);
        }
        int dl=0;
        for (int s : set){
            if (!set.contains(s-1)){
                int s2=s;
                int count=1;
                while (set.contains(s2+1)){
                    count++;
                    s2++;

                }
                dl = Math.max(dl,count);
            }
        }
        return dl;

    }
}