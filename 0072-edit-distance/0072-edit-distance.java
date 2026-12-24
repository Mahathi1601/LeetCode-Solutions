class Solution {
    public int minDistance(String word1, String word2) {
        int n = word1.length();
        int m = word2.length();
        int[][] dp = new int[n+1][m+1];
        for(int i=0;i<=n;i++){
            Arrays.fill(dp[i],-1);
        }
        return countM(word1,word2,n,m,dp);
    }
    public static int countM(String s1, String s2, int i, int j, int[][] dp){
        if(i==0){
            return j;
        }
        if(j==0){
            return i;
        }
        if(dp[i][j]!=-1){
            return dp[i][j];
        }
        if(s1.charAt(i-1)==s2.charAt(j-1)){
            dp[i][j] = 0+countM(s1,s2,i-1,j-1,dp);
        }else{
            dp[i][j] = Math.min(1+countM(s1,s2,i,j-1,dp),Math.min(1+countM(s1,s2,i-1,j,dp),1+countM(s1,s2,i-1,j-1,dp)));
        }
        return dp[i][j];
    }
}