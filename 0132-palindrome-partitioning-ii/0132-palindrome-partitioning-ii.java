class Solution {
    public int minCut(String s) {
        int n = s.length();
        int[] dp = new int[n+1];
        return findR(s,n,dp);
    }
    public static int findR(String s, int n, int[] dp){
        dp[n] = 0;
        for(int i=n-1;i>=0;i--){
            int min = Integer.MAX_VALUE;
            for(int j=i;j<n;j++){
                if(isPalindrome(s,i,j)){
                    int cost = (j==n-1)?0:1+dp[j+1];
                    min = Math.min(min,cost);
                }
            }
            dp[i]=min;
        }
        return dp[0];
    }
    public static boolean isPalindrome(String s, int i, int j) {
        while(i < j) {
            if(s.charAt(i) != s.charAt(j)) {
                return false;
            }
            i++;
            j--;
        }
        return true;
    }
}