class Solution {
    public int maxProfit(int[] prices, int fee) {
        int n = prices.length;
        int[][] dp = new int[n][2];
        for(int i=0;i<n;i++){
            Arrays.fill(dp[i],-1);
        }
        return findM(0,1,prices,n,dp,fee);
    }
    public static int findM(int ind, int buy, int[] a, int n, int[][] dp, int fee){
        if(ind==n){
            return 0;
        }
        if(dp[ind][buy]!=-1){
            return dp[ind][buy];
        }
        int profit = 0;
        if(buy==1){
            dp[ind][buy] = Math.max(-a[ind]+findM(ind+1,0,a,n,dp,fee),0+findM(ind+1,1,a,n,dp,fee));
        }else{
            dp[ind][buy] = Math.max(a[ind]-fee+findM(ind+1,1,a,n,dp,fee),0+findM(ind+1,0,a,n,dp,fee));
        }
        return dp[ind][buy];
    }
}