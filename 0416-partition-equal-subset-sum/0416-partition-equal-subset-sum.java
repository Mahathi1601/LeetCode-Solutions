class Solution {
    public boolean canPartition(int[] nums) {
        int total = 0;
        for(int i=0;i<nums.length;i++){
            total += nums[i];
        }
        if(total%2!=0){
            return false;
        }
        int n = nums.length;
        int[][] dp = new int[n][(total/2)+1];
        for(int i=0;i<n;i++){
            Arrays.fill(dp[i],-1);
        }
        return checkT(total/2,nums,n,dp);
        
    }
    public static boolean checkT(int k, int[] arr, int n, int[][] dp){
        for(int i=0;i<n;i++){
            dp[i][0] = 1;
        }
        if(arr[0]<=k){
            dp[0][arr[0]] = 1;
        }
        for(int ind=1;ind<n;ind++){
            for(int target=1;target<=k;target++){
                boolean notTake = dp[ind-1][target]==1; 
                boolean take = false;
                if(target>=arr[ind]){
                    take = dp[ind-1][target-arr[ind]]==1; 
                }
                dp[ind][target]= (take||notTake)?1:0;
            }
        }
        return dp[n-1][k]==1;
    }
}