class Solution {
    public int lengthOfLIS(int[] nums) {
        int n = nums.length;
        return findM(nums,n);
    }
    public static int findM(int[] nums,int n){
        int[] next = new int[n+1];
        int[] cur = new int[n+1];
        for(int ind=n-1;ind>=0;ind--){
            for(int prev=ind-1;prev>=-1;prev--){
                int len = 0+next[prev+1];
                if(prev==-1 || nums[ind]>nums[prev]){
                    len = Math.max(len,1+next[ind+1]);
                }
                cur[prev+1] = len;
            }
            int[] temp = next;
            next = cur;
            cur = next;
        }
        return next[0];
    }
}