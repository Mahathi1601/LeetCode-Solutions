class Solution {
    public int maxProfit(int[] prices) {
        int n = prices.length;
        return findSO(prices,n);
    }
    public static int findSO(int[] a, int n){
        int[] f1 = new int[2];
        int[] f2 = new int[2];
        int[] cur = new int[2];
        for(int ind=n-1;ind>=0;ind--){
            cur[1] = Math.max(-a[ind]+f1[0],0+f1[1]);
            cur[0] = Math.max(a[ind]+f2[1],0+f1[0]);
            int[] temp = f2;
            f2 = f1;
            f1 = cur;
            cur = temp;
        }
        return f1[1];
    }
}