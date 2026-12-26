class Solution {
    public int maxProfit(int[] prices) {
        int n = prices.length;
        int[][][] dp = new int[n+1][2][3];
        for(int i=0;i<n;i++){
            for(int j=0;j<2;j++){
                Arrays.fill(dp[i][j],-1);
            }
        }
        return findT(prices,n,dp);
    }
    public static int findT(int[] a ,int n, int[][][] dp){
        for(int ind=0;ind<n;ind++){
            for(int buy=0;buy<=1;buy++){
                dp[ind][buy][0] = 0;
            }
        }
        for(int buy=0;buy<=1;buy++){
            for(int cap=1;cap<=2;cap++){
                dp[n][buy][cap]=0;
            }
        }
        for(int ind=n-1;ind>=0;ind--){
            for(int buy=0;buy<=1;buy++){
                for(int cap=1;cap<=2;cap++){
                    if(buy==1){
                        dp[ind][buy][cap] = Math.max(-a[ind]+dp[ind+1][0][cap],0+dp[ind+1][1][cap]);
                    }else{
                        dp[ind][buy][cap] = Math.max(a[ind]+dp[ind+1][1][cap-1],0+dp[ind+1][0][cap]);
                    }
                }
            }
        }
        return dp[0][1][2];
    }
}