class Solution {
    public int maxProfit(int[] prices) {
        int n = prices.length;
        int[][] dp = new int[n][2];
        for(int i=0;i<n;i++){
            Arrays.fill(dp[i],-1);
        }
        return findM(prices,n,0,1,dp);
    }
    public static int findM(int[] a, int n, int ind, int buy, int[][] dp){
        if(ind>=n){
            return 0;
        }
        if(dp[ind][buy]!=-1){
            return dp[ind][buy];
        }
        if(buy==1){
            return dp[ind][buy] = Math.max(-a[ind]+findM(a,n,ind+1,0,dp),0+findM(a,n,ind+1,1,dp));
        }else{
            return dp[ind][buy] = Math.max(a[ind]+findM(a,n,ind+2,1,dp),0+findM(a,n,ind+1,0,dp));
        }
    }
}