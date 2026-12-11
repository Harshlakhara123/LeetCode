class Solution {
    public boolean checkIfPangram(String s) {
        int[] freq = new int[26];
        for(char c: s.toCharArray()){
            freq[c-'a']++;
        }
        for(int x: freq){
            if(x == 0)return false;
        }
        return true;
    }
}