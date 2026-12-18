class Solution {
    public List<String> topKFrequent(String[] words, int k) {
        HashMap<String,Integer>mp = new HashMap<>();
        for(String word: words){
            mp.put(word,mp.getOrDefault(word,0)+1);
        }
        PriorityQueue<String>pq = new PriorityQueue<>(
            (a,b) -> {
            int fa = mp.get(a);
            int fb = mp.get(b);

            if(fa == fb)return b.compareTo(a);
            return Integer.compare(fa,fb);
        });

        for(String word: mp.keySet()){
            pq.offer(word);
            if(pq.size() > k)pq.poll();
        }
        List<String>ans = new ArrayList<>();
        while(!pq.isEmpty())ans.add(pq.poll());
        Collections.reverse(ans);
        return ans;
    }
}