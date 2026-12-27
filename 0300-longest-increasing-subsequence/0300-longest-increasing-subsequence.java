class Solution {
    public int lengthOfLIS(int[] nums) {
        int n = nums.length;
        int[][] dp = new int[n][n+1];
        for(int i=0;i<n;i++){
            Arrays.fill(dp[i],-1);
        }
        return findM(nums,n,0,-1,dp);
    }
    public static int findM(int[] nums,int n , int ind, int prev, int[][] dp){
        if(ind==n){
            return 0;
        }
        if(dp[ind][prev+1]!=-1){
            return dp[ind][prev+1];
        }
        int len = 0+findM(nums,n,ind+1,prev,dp);
        if(prev==-1 || nums[ind]>nums[prev]){
            len = Math.max(len,1+findM(nums,n,ind+1,ind,dp));
        }
        return dp[ind][prev+1] = len;
    }
}