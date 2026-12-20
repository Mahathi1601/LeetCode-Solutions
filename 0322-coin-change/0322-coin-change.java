class Solution {
    public int coinChange(int[] coins, int amount) {
        int n = coins.length;
        int cnt = countSO(coins,coins.length,amount);
        if(cnt >= (int)1e9){
            return -1;
        }
        return cnt;
    }
    public static int countSO(int[] a , int n, int T){
        int[] prev= new int[T+1];
        int[] cur = new int[T+1];
        for(int t=0;t<=T;t++){
            if(t%a[0]==0){
                prev[t] = t/a[0];
            }else{
                prev[t] = (int)1e9;
            }
        }
        for(int idx=1;idx<n;idx++){
            Arrays.fill(cur,(int)1e9);
            for(int t=0;t<=T;t++){
                int notTake = 0 + prev[t];
                int take = (int)1e9;
                if(a[idx]<=t){
                    take = 1 + cur[t-a[idx]];
                }
                cur[t] = Math.min(notTake,take);
            }
            prev = cur.clone();
        }
        return prev[T];
    }
}