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
        return checkM(nums.length-1,total/2,nums,dp);
        
    }
    public static boolean checkM(int ind , int target, int[] arr, int[][] dp){
        if(target==0){
            return true;
        }
        if(ind==0){
            return arr[0]==target;
        }
        if(dp[ind][target]!=-1){
            return dp[ind][target]==1;
        }
        boolean notTake = checkM(ind-1, target, arr, dp);
        boolean take = false;
        if(target>=arr[ind]){
            take = checkM(ind-1, target-arr[ind], arr, dp);
        }
        boolean ans = take||notTake;
        dp[ind][target] = ans?1:0;
        return ans;
    }
}