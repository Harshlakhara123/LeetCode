class Solution {
    public String toLowerCase(String s) {
        StringBuilder ans = new StringBuilder("");
        for(char c: s.toCharArray()){
            ans.append(Character.toLowerCase(c));
        }
        return new String(ans);
    }
}