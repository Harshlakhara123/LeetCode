class Solution {
    public boolean checkIfPangram(String s) {
        int seen = 0;
        for(char c: s.toCharArray()){
            int ci = c - 'a';
            seen = seen | (1<<ci);
        }
        return seen == (1<<26)-1;
    }
}