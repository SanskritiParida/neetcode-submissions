class Solution {
    public boolean isIsomorphic(String s, String t) {
        int[] count1 = new int[256];
        int[] count2 = new int[256];
        for(int i = 0; i < s.length(); i++){
            char ch = s.charAt(i);
            char ch1 = t.charAt(i);
            if(count1[ch] != count2[ch1]){
                return false;
            }
            count1[ch] = i + 1;
            count2[ch1] = i + 1;

        }
        return true;
    }
}