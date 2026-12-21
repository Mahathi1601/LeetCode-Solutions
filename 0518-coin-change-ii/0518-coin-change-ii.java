class Solution {
    public int change(int amount, int[] coins) {
        int n = coins.length;
        int[][] dp = new int[n][amount+1];
        for(int i=0;i<n;i++){
            Arrays.fill(dp[i],-1);
        }
        return countSO(n,amount,coins);
    }
    public static int countSO(int n, int T , int[] a){
        int[] prev = new int[T+1];
        int[] cur = new int[T+1];
        for(int t=0;t<=T;t++){
            prev[t] = ((t%a[0]==0)?1:0);
        }
        for(int idx=1;idx<n;idx++){
            for(int t=0;t<=T;t++){
                int notTake = prev[t];
                int take = 0;
                if(a[idx]<=t){
                    take = cur[t-a[idx]];
                }
                cur[t] = take+notTake;
            }
            prev = cur.clone();
        }
        return prev[T];
    }
}