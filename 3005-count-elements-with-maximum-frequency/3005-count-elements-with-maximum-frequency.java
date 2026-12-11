class Solution {
    public int maxFrequencyElements(int[] nums) {
        HashMap<Integer,Integer>mp = new HashMap<>();
        int maxFreq = -1;
        for(int x: nums){
            mp.put(x , mp.getOrDefault(x,0) + 1);
            maxFreq = Math.max(maxFreq,mp.get(x));
        }
        int ans = 0;
        for(int f : mp.values()){
            if(f == maxFreq)ans += f;
        }
        return ans;
    }
}