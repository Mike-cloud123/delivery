class Solution {
    public boolean canConstruct(String ransomNote, String magazine) {
        Map <Character, Integer> map = new HashMap<>();
        for (int i=0; i<magazine.length(); i++){
            char bukva=magazine.charAt(i);
            map.put(bukva,map.getOrDefault(bukva,0)+1);
        }
        for (int i=0; i<ransomNote.length(); i++){
            char bukva2=ransomNote.charAt(i);
            if(map.containsKey(bukva2)){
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