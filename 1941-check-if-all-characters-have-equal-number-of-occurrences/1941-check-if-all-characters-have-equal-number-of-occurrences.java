class Solution {
    public boolean areOccurrencesEqual(String s) {
        HashMap<Character,Integer>mp = new HashMap<>();
        int maxFreq = -1;
        for(char c: s.toCharArray()){
            mp.put(c,mp.getOrDefault(c,0) + 1);
            maxFreq = Math.max(maxFreq,mp.get(c));
        }
        for(int v : mp.values()){
            if(v != maxFreq)return false;
        }
        return true;
    }
}