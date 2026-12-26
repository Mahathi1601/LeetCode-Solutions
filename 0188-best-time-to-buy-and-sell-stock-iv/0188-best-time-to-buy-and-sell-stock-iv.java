class Solution {
    public int maxProfit(int k, int[] prices) {
        int n = prices.length;
        return find2SO(prices,n,k);
    }
    public static int find2SO(int[] a , int n, int k){
        int[] prev = new int[2*k+1];
        int[] cur = new int[2*k+1];
        for(int ind=n-1;ind>=0;ind--){
            for(int x=2*k-1;x>=0;x--){
                if(x%2==0){
                    cur[x] = Math.max(-a[ind]+prev[x+1],0+prev[x]);
                }else{
                    cur[x] = Math.max(a[ind]+prev[x+1],0+prev[x]);
                }
            }
            int[] temp = prev;
            prev = cur;
            cur = temp;
        }
        return prev[0];
    }
}