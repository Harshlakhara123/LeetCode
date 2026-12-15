class Solution {
    public String predictPartyVictory(String senate) {
        int n = senate.length();
        Queue<Integer> r = new LinkedList<>();
        Queue<Integer> d = new LinkedList<>();
        
        for (int i = 0; i < n; i++) {
            if (senate.charAt(i) == 'R') {
                r.offer(i);
            } else {
                d.offer(i);
            }
        }
        
        while (!r.isEmpty() && !d.isEmpty()) {
            int rIndex = r.poll();
            int dIndex = d.poll();
            
            if (rIndex < dIndex) {
                r.offer(rIndex + n);
            } else {
                d.offer(dIndex + n);
            }
        }
        
        return d.isEmpty() ? "Radiant" : "Dire";
    }
}