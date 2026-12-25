class Solution {
    public int maxProfit(int[] prices) {
        int n = prices.length;
        int[][] dp = new int[n][2];
        for(int i=0;i<n;i++){
            Arrays.fill(dp[i],-1);
        }
        return find(0,1,prices,n,dp);
    }
    public static int find(int ind, int buy, int[] a, int n, int[][] dp){
        if(ind==n){
            return 0;
        }
        if(dp[ind][buy]!=-1){
            return dp[ind][buy];
        }
        int profit = 0;
        if(buy==1){
            dp[ind][buy] = Math.max(-a[ind]+find(ind+1,0,a,n,dp),0+find(ind+1,1,a,n,dp));
        }else{
            dp[ind][buy] = Math.max(a[ind]+find(ind+1,1,a,n,dp),0+find(ind+1,0,a,n,dp));
        }
        return dp[ind][buy];
    }
}