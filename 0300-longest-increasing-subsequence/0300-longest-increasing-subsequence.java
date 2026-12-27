class Solution {
    public int lengthOfLIS(int[] nums) {
        int n = nums.length;
        int[] dp = new int[n];
        Arrays.fill(dp,1);
        return findM(nums,n,dp);
    }
    public static int findM(int[] nums,int n, int[] dp){
        int maxi = 1;
        for(int ind=0;ind<n;ind++){
            for(int prev=0;prev<ind;prev++){
                if(nums[ind]>nums[prev]){
                    dp[ind] = Math.max(dp[ind],1+dp[prev]);
                }
            }
            maxi = Math.max(maxi,dp[ind]);
        }
        return maxi;
    }
}