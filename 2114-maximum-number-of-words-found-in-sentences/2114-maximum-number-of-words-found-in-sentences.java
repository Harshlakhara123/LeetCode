class Solution {
    int countWords(String s){
        int count = 0;
        for(char c: s.toCharArray()){
            if(c == ' ')count++;
        }
        return count+1;
    }
    public int mostWordsFound(String[] sentences) {
        int ans = 0;
        for(String s: sentences){
            ans = Math.max(ans,countWords(s));
        }
        return ans;
    }
}