class Solution {
    public int firstUniqChar(String s) {
        Map <Character, Integer> map = new HashMap<>();
        for (int i=0; i<s.length(); i++){
            char bukva = s.charAt(i);
            map.put(bukva,map.getOrDefault(bukva,0)+1);
        }
        for (int i=0; i<s.length(); i++){
            int a = map.getOrDefault(s.charAt(i),0);
            if (a==1){
                return i;
            }
        }
        return -1;
    }
}