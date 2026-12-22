class Solution {
    int solve(int i , int sum , int total , int[]stones ,int[][] dp){
        if(i == stones.length){
            return Math.abs(total - 2 * sum);
        }
        if(dp[i][sum] != -1)return dp[i][sum];
        int take = solve(i+1,sum+stones[i],total,stones,dp);
        int notTake = solve(i+1 , sum , total , stones,dp);
        return dp[i][sum] = Math.min(take,notTake);
    }
    public int lastStoneWeightII(int[] stones) {
        int n = stones.length;
        int total = 0;
        for(int s : stones){
            total += s;
        }
        int[][] dp = new int[n][total+1];
        for(int[] row : dp){
            Arrays.fill(row,-1);
        }
        return solve(0,0,total,stones,dp);
    }
}