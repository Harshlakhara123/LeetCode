class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        HashMap<Integer,Integer>mp = new HashMap<>();
        for(int x : nums){
            mp.put(x,mp.getOrDefault(x,0)+1);
        }
        PriorityQueue<int[]> pq = new PriorityQueue<>(
            (a,b) -> Integer.compare(a[1],b[1])
        );

        for(Map.Entry<Integer,Integer> e : mp.entrySet()){
            pq.offer(
                new int[]{
                    e.getKey(),
                    e.getValue()
                }
            );
            if(pq.size() > k)pq.poll();
        }
        int ans[] = new int[k];
        for(int i = 0 ; i < k ; i++){
            ans[i] = pq.poll()[0];
        }
        return ans;
    }
}