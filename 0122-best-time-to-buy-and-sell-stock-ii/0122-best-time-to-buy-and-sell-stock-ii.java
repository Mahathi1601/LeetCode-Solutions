class Solution {
    public int maxProfit(int[] prices) {
        int n = prices.length;
        return find(prices,n);
    }
    public static int find(int[] a, int n){
        int aheadNotBuy = 0;
        int aheadBuy =0;
        for(int i=n-1;i>=0;i--){
            int curBuy = Math.max(-a[i]+aheadNotBuy,0+aheadBuy);
            int curNotBuy = Math.max(a[i]+aheadBuy,0+aheadNotBuy);
            aheadNotBuy = curNotBuy;
            aheadBuy = curBuy;
        }
        return aheadBuy;
    }
}