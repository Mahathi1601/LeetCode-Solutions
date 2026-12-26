class Solution {
    public int maxProfit(int[] prices) {
        int n = prices.length;
        return find2SO(prices,n);
    }
    public static int find2SO(int[] a , int n){
        int[] prev = new int[5];
        int[] cur = new int[5];
        for(int ind=n-1;ind>=0;ind--){
            for(int x=3;x>=0;x--){
                if(x%2==0){
                    cur[x] = Math.max(-a[ind]+prev[x+1],0+prev[x]);
                }else{
                    cur[x] = Math.max(a[ind]+prev[x+1],0+prev[x]);
                }
            }
            prev = cur.clone();
        }
        return prev[0];
    }
}