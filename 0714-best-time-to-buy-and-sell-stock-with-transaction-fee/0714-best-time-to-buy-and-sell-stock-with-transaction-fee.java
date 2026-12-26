class Solution {
    public int maxProfit(int[] prices, int fee) {
        int n = prices.length;
        int[][] dp = new int[n+1][2];
        return findT(prices,n,dp,fee);
    }
    public static int findT(int[] a, int n, int[][] dp, int fee){
        dp[n][0] = 0;
        dp[n][1] = 0;
        for(int i=n-1;i>=0;i--){
            for(int buy=0;buy<=1;buy++){
                if(buy==1){
                    dp[i][buy] = Math.max(-a[i]+dp[i+1][0],0+dp[i+1][1]);
                }else{
                    dp[i][buy] = Math.max(a[i]-fee+dp[i+1][1],0+dp[i+1][0]);
                }
            }
        }
        return dp[0][1];
    }
}