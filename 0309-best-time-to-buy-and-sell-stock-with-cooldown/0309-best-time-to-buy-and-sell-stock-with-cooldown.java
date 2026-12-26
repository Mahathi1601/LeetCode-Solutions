class Solution {
    public int maxProfit(int[] prices) {
        int n = prices.length;
        int[][] dp = new int[n+2][2];
        return findT(prices,n,dp);
    }
    public static int findT(int[] a, int n, int[][] dp){
        for(int ind=n-1;ind>=0;ind--){
            for(int buy=0;buy<=1;buy++){
                if(buy==1){
                    dp[ind][buy] = Math.max(-a[ind]+dp[ind+1][0],0+dp[ind+1][1]);
                }else{
                    dp[ind][buy] = Math.max(a[ind]+dp[ind+2][1],0+dp[ind+1][0]);
                }
            }
        }
        return dp[0][1];
    }
}