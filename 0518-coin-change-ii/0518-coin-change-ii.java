class Solution {
    public int change(int amount, int[] coins) {
        int n = coins.length;
        int[][] dp = new int[n][amount+1];
        for(int i=0;i<n;i++){
            Arrays.fill(dp[i],-1);
        }
        return countR(coins.length-1,amount,coins,dp);
    }
    public static int countR(int idx, int T , int[] a, int[][] dp){
        if(idx==0){
            return ((T%a[0]==0)?1:0);
        }
        if(dp[idx][T]!=-1){
            return dp[idx][T];
        }
        int notTake = countR(idx-1,T,a,dp);
        int take = 0;
        if(a[idx]<=T){
            take = countR(idx,T-a[idx],a,dp);
        }
        dp[idx][T] = take+notTake;
        return dp[idx][T];
    }
}