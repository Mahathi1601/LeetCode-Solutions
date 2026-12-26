class Solution {
    public int maxProfit(int[] prices) {
        int n = prices.length;
        int[][] dp2 = new int[n][4];
        for(int i=0;i<n;i++){
            Arrays.fill(dp2[i],-1);
        }
        return find2R(prices,n,dp2,0,0);
    }
    public static int find2R(int[] a , int n, int[][] dp, int ind , int x){
        if(ind==n || x==4){
            return 0;
        }
        if(dp[ind][x]!=-1){
            return dp[ind][x];
        }
        if(x%2==0){
            return dp[ind][x] = Math.max(-a[ind]+find2R(a,n,dp,ind+1,x+1),0+find2R(a,n,dp,ind+1,x));
        }else{
            return dp[ind][x] = Math.max(a[ind]+find2R(a,n,dp,ind+1,x+1),0+find2R(a,n,dp,ind+1,x));
        }
    }
}