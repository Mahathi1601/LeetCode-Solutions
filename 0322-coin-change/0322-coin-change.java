class Solution {
    public int coinChange(int[] coins, int amount) {
        int n = coins.length;
        int[][] dp = new int[n][amount+1];
        for(int i=0;i<n;i++){
            Arrays.fill(dp[i],-1);
        }
        int cnt = countM(coins,coins.length-1,amount,dp);
        if(cnt >= (int)1e9){
            return -1;
        }
        return cnt;
    }
    public static int countM(int[] a , int idx, int T,int[][] dp){
        if(idx==0){
            if(T%a[idx]==0){
                return T/a[idx];
            }else{
                return (int)1e9;
            }
        }
        if(dp[idx][T]!=-1){
            return dp[idx][T];
        }
        int notTake = 0+countM(a,idx-1,T,dp);
        int take = (int)1e9;
        if(a[idx]<=T){
            take = 1+countM(a,idx,T-a[idx],dp);
        }
        return dp[idx][T] = Math.min(notTake,take);
    }
}