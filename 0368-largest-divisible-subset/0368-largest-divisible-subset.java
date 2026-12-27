class Solution {
    public List<Integer> largestDivisibleSubset(int[] nums) {
        int n = nums.length;
        if(n == 0) return new ArrayList<>();
        Arrays.sort(nums);
        int[] dp = new int[n];
        int[] hash = new int[n];
        Arrays.fill(dp,1);
        int maxi = 1;
        int last = 0;
        for(int i=1;i<n;i++){
            hash[i] = i;
            for(int j=0;j<i;j++){
                if(nums[i]%nums[j]==0 && 1+dp[j]>dp[i]){
                    dp[i] = 1+dp[j];
                    hash[i] = j;
                }
            }
            if(dp[i]>maxi){
                maxi = dp[i];
                last = i;
            }
        }
        int[] list = new int[maxi];
        list[0] = nums[last];
        int idx = 1;
        while(hash[last]!=last){
            last = hash[last];
            list[idx++]=nums[last];
        }
        ArrayList<Integer> ls = new ArrayList<>();
        for(int i=maxi-1;i>=0;i--){
            ls.add(list[i]);
        }
        return ls;
    }
}
