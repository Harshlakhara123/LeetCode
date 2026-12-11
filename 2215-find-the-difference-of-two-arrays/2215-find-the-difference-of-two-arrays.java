class Solution {
    public List<List<Integer>> findDifference(int[] nums1, int[] nums2) {
        HashMap<Integer,Integer>m1 = new HashMap<>();
        HashMap<Integer,Integer>m2 = new HashMap<>();
        List<Integer>ans0 = new ArrayList<>();
        List<Integer>ans1 = new ArrayList<>();
        List<List<Integer>>ans = new ArrayList<>();
        for(int x: nums1){
            m1.put(x,m1.getOrDefault(x,0)+1);
        }
        for(int x: nums2){
            m2.put(x,m2.getOrDefault(x,0)+1);
        }
        for(int k : m1.keySet()){
            if(m2.containsKey(k) == false)ans0.add(k);
        }
        for(int k : m2.keySet()){
            if(m1.containsKey(k) == false)ans1.add(k);
        }
        ans.add(ans0);
        ans.add(ans1);
        return ans;
    }
}