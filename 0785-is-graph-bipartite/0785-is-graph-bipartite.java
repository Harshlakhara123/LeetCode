class Solution {
    boolean bfs(int start , int[] color , int[][] graph){
        Queue<Integer>q = new ArrayDeque<>();
        q.offer(start);
        color[start] = 0;
        while(!q.isEmpty()){
            int curr = q.poll();
            for(int neighbour : graph[curr]){
                if(color[neighbour] == -1){
                    color[neighbour] = 1 - color[curr];
                    q.offer(neighbour);
                }
                else if(color[neighbour] == color[curr])return false;
            }
        }
        return true;
    }
    public boolean isBipartite(int[][] graph) {
        int n = graph.length;
        int[] color = new int[n];
        Arrays.fill(color,-1);
        for(int i = 0 ; i < n ; i++){
            if(color[i] == -1){
                if(!bfs(i,color,graph))return false;
            }
        }
        return true;
    }
}