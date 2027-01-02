class Solution {
    public int maxSumAfterPartitioning(int[] arr, int k) {
        int n = arr.length;
        int[] dp = new int[n+1];
        return findM(arr,n,k,dp);
    }
    public static int findM(int[] arr, int n, int k,int[] dp){
        dp[n]=0;
        for(int i=n-1;i>=0;i--){
            int len=0;
            int maxAns = Integer.MIN_VALUE;
            int max = Integer.MIN_VALUE;
            for(int j=i;j<Math.min(n,i+k);j++){
                len++;
                max = Math.max(max,arr[j]);
                int sum = (len*max)+dp[j+1];
                maxAns = Math.max(maxAns,sum);
            }
            dp[i]=maxAns;
        }
        return dp[0];
    }
}