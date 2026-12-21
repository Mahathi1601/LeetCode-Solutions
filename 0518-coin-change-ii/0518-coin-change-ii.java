class Solution {
    public int change(int amount, int[] coins) {
        int n = coins.length;
        int[][] dp = new int[n][amount+1];
        for(int i=0;i<n;i++){
            Arrays.fill(dp[i],-1);
        }
        return countT(n,amount,coins,dp);
    }
    public static int countT(int n, int T , int[] a, int[][] dp){
        for(int t=0;t<=T;t++){
            dp[0][t] = ((t%a[0]==0)?1:0);
        }
        for(int idx=1;idx<n;idx++){
            for(int t=0;t<=T;t++){
                int notTake = dp[idx-1][t];
                int take = 0;
                if(a[idx]<=t){
                    take = dp[idx][t-a[idx]];
                }
                dp[idx][t] = take+notTake;
            }
        }
        return dp[n-1][T];
    }
}