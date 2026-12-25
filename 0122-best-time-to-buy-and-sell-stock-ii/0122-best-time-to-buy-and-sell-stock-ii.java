class Solution {
    public int maxProfit(int[] prices) {
        int n = prices.length;
        int[][] dp = new int[n+1][2];
        for(int i=0;i<=n;i++){
            Arrays.fill(dp[i],-1);
        }
        return find(prices,n);
    }
    public static int find(int[] a, int n){
        int[] ahead = new int[2];
        int[] cur = new int[2];
        ahead[0]=ahead[1]=0;
        for(int i=n-1;i>=0;i--){
            for(int buy=0;buy<=1;buy++){
                int profit =0;
                if(buy==1){
                    profit = Math.max(-a[i]+ahead[0],0+ahead[1]);
                }else{
                    profit = Math.max(a[i]+ahead[1],0+ahead[0]);
                }
                cur[buy]=profit;
            }
            int[] temp = ahead;
            ahead = cur;
            cur = temp;
        }
        return ahead[1];
    }
}