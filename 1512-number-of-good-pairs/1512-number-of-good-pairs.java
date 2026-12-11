class Solution {
    public int numIdenticalPairs(int[] nums) {
        int ans = 0;
        HashMap<Integer,Integer>mp = new HashMap<>();
        for(int x: nums){
            if(mp.containsKey(x)){
                ans += mp.get(x);
            }
            mp.put(x,mp.getOrDefault(x,0)+1);
        }
        return ans;
    }
}