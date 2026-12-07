class Solution {
    public boolean isAnagram(String s, String t) {
        if (s.length() != t.length()) {
            return false;
        }
        Map <Character, Integer> map = new HashMap<>();
        for (int i=0; i<s.length(); i++){
            char bukva = s.charAt(i);
            map.put(bukva,map.getOrDefault(bukva,0)+1);
        }
        for (int i=0; i<t.length(); i++){
            char bukva2 = t.charAt(i);
            if (map.containsKey(bukva2)){
                int kolvo=map.get(bukva2)-1;
                if (kolvo<0){
                    return false;
                }
                else {map.put(bukva2,kolvo);}
            }
            else {return false;}
        }
        return true;
    }
}