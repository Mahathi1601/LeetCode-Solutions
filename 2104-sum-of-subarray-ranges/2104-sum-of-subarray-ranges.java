class Solution {
    public long subArrayRanges(int[] nums) {
        long sum = 0;
        int n = nums.length;
        for(int i=0;i<n;i++){
           
                int max = Integer.MIN_VALUE;
                int min = Integer.MAX_VALUE;
                for(int k=i;k<n;k++){
                    max = Math.max(max,nums[k]);
                    min = Math.min(min,nums[k]);
                    sum+=(max-min);
                }
                
            
        }
        return sum;
    }
}