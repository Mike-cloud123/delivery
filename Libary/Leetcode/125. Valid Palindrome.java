class Solution {
    public boolean isPalindrome(String s) {
        String st = s.replaceAll("[^a-zA-Z0-9]", "").toLowerCase();
        for (int i=0, j=st.length()-1; i<st.length()/2; i++, j--){
            if (st.charAt(i)!=st.charAt(j)){
                return false;
            }
        }
        return true;
    }
}