class Solution {
    public int coinChange(int[] coins, int amount) {
        int n = coins.length;
        int[][] dp = new int[n][amount+1];
        for(int i=0;i<n;i++){
            Arrays.fill(dp[i],-1);
        }
        int cnt = countT(coins,coins.length,amount,dp);
        if(cnt >= (int)1e9){
            return -1;
        }
        return cnt;
    }
    public static int countT(int[] a , int n, int T,int[][] dp){
        for(int t=0;t<=T;t++){
            if(t%a[0]==0){
                dp[0][t] = t/a[0];
            }else{
                dp[0][t] = (int)1e9;
            }
        }
        for(int idx=1;idx<n;idx++){
            for(int t=0;t<=T;t++){
                int notTake = 0 + dp[idx-1][t];
                int take = (int)1e9;
                if(a[idx]<=t){
                    take = 1 + dp[idx][t-a[idx]];
                }
                dp[idx][t] = Math.min(notTake,take);
            }
        }
        return dp[n-1][T];
    }
}