class Solution {
    public int maxProfit(int[] prices, int fee) {
        int n = prices.length;
        return findVO(prices,n,fee);
    }
    public static int findVO(int[] a, int n, int fee){
        int aheadNotBuy = 0;
        int aheadBuy =0;
        for(int i=n-1;i>=0;i--){
            int curBuy = Math.max(-a[i]+aheadNotBuy,0+aheadBuy);
            int curNotBuy = Math.max(a[i]-fee+aheadBuy,0+aheadNotBuy);
            aheadNotBuy = curNotBuy;
            aheadBuy = curBuy;
        }
        return aheadBuy;
    }
}