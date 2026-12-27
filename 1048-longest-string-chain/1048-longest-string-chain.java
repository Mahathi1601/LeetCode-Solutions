class Solution {
    public int longestStrChain(String[] words) {
        int n = words.length;
        Arrays.sort(words, (a,b) -> a.length()-b.length());
        int[] dp = new int[n];
        Arrays.fill(dp,1);
        return find(words,n,dp);
    }
    public static int find(String[] str,int n, int[] dp){
        int maxi = 1;
        for(int i=0;i<n;i++){
            for(int j=0;j<i;j++){
                if(compare(str[i],str[j]) && dp[j]+1>dp[i]){
                    dp[i] = 1+dp[j];
                }
            }
            maxi = Math.max(maxi,dp[i]);
        }
        return maxi;
    }
    public static boolean compare(String s1,String s2) {
        if(s1.length()!=s2.length()+1) {
            return false;
        }
        int i=0,j=0;
        while(i<s1.length()) {
            if(j<s2.length() && s1.charAt(i)==s2.charAt(j)) {
                i++;
                j++;
            }
            else {
                i++;
            }
        }
        return j==s2.length();
    }
}