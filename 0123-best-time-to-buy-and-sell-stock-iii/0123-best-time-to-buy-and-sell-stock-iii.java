class Solution {
    public int maxProfit(int[] prices) {
        int n = prices.length;
        int[][][] dp = new int[n][2][3];
        for(int i=0;i<n;i++){
            for(int j=0;j<2;j++){
                Arrays.fill(dp[i][j],-1);
            }
        }
        return findM(prices,n,0,1,2,dp);
    }
    public static int findM(int[] a ,int n, int ind, int buy, int cap, int[][][] dp){
        if(cap==0){
            return 0;
        }
        if(ind==n){
            return 0;
        }
        if(dp[ind][buy][cap]!=-1){
            return dp[ind][buy][cap];
        }
        if(buy==1){
            return dp[ind][buy][cap] = Math.max(-a[ind]+findM(a,n,ind+1,0,cap,dp),0+findM(a,n,ind+1,1,cap,dp));
        }else{
            return dp[ind][buy][cap] = Math.max(a[ind]+findM(a,n,ind+1,1,cap-1,dp),0+findM(a,n,ind+1,0,cap,dp));
        }
        //return dp[ind][buy][cap];
    }
}