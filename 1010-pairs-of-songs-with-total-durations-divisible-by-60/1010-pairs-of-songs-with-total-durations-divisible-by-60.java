class Solution {
    public int numPairsDivisibleBy60(int[] time) {
        int ans = 0;
        int[] rem = new int[60];
        HashMap<Integer,Integer>mp = new HashMap<>();
        for(int t: time){
            int r = t%60;
            int req = (r == 0)?0:60-r;
            ans += rem[req];
            rem[r]++;
        }
        return ans;
    }
}