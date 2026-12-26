class Solution {
    public int maxProfit(int k, int[] prices) {
        int n = prices.length;
        int[][] dp2 = new int[n][2*k];
        for(int i=0;i<n;i++){
            Arrays.fill(dp2[i],-1);
        }
        return find2M(prices,n,dp2,0,0,k);
    }
    public static int find2M(int[] a , int n, int[][] dp, int ind , int x, int k){
        if(ind==n || x==2*k){
            return 0;
        }
        if(dp[ind][x]!=-1){
            return dp[ind][x];
        }
        if(x%2==0){
            return dp[ind][x] = Math.max(-a[ind]+find2M(a,n,dp,ind+1,x+1,k),0+find2M(a,n,dp,ind+1,x,k));
        }else{
            return dp[ind][x] = Math.max(a[ind]+find2M(a,n,dp,ind+1,x+1,k),0+find2M(a,n,dp,ind+1,x,k));
        }
    }
}