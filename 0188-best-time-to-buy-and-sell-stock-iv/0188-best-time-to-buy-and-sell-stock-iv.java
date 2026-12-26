class Solution {
    public int maxProfit(int k, int[] prices) {
        int n = prices.length;
        int[][] dp2 = new int[n+1][2*k+1];
        return find2T(prices,n,k,dp2);
    }
    public static int find2T(int[] a , int n, int k , int[][] dp){
        for(int i=0;i<=2*k;i++){
            dp[n][i] = 0; 
        }
        for(int i=0;i<n;i++){
            dp[i][2*k] = 0;
        }
        for(int ind=n-1;ind>=0;ind--){
            for(int x=2*k-1;x>=0;x--){
                if(x%2==0){
                    dp[ind][x] = Math.max(-a[ind]+dp[ind+1][x+1],0+dp[ind+1][x]);
                }else{
                    dp[ind][x] = Math.max(a[ind]+dp[ind+1][x+1],0+dp[ind+1][x]);
                }
            }
        }
        return dp[0][0];
    }
}