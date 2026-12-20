class Solution {
    public int findTargetSumWays(int[] nums, int target) {
        int total = 0;
        int n = nums.length;
        for(int i=0;i<n;i++){
            total+=nums[i];
        }
        if(Math.abs(target)>total) return 0;
        if(total-target<0 || (total-target)%2!=0){
            return 0;
        }
        return countR(n-1,(total-target)/2,nums);
        
    }
    public static int countR(int idx, int s, int[] arr){
        if(idx==0){
            if(s==0 && arr[0]==0) return 2;
            if(s==0 || arr[0]==s) return 1;
            return 0;
        }
        int notPick = countR(idx-1,s,arr);
        int pick = 0;
        if(arr[idx]<=s){
            pick = countR(idx-1,s-arr[idx],arr);
        }
        return pick+notPick;

    }
}