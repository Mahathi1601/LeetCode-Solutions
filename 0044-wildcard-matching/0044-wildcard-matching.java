class Solution {
    public boolean isMatch(String s, String p) {
        int m = s.length();
        int n = p.length();
        //System.out.println(compareR(s,p,n,m));
        Boolean[][] dp = new Boolean[n+1][m+1];
        return compareR(p,s,n,m,dp);
    }
    public static boolean compareR(String s1, String s2 , int n , int m, Boolean[][] dp){
        dp[0][0] = true;
        for(int j=1;j<=m;j++){
            dp[0][j] = false;
        }
        for(int i=1;i<=n;i++){
            boolean flag = true;
            for(int x=1;x<=i;x++){
                if(s1.charAt(x-1)!='*'){
                    flag = false;
                    break;
                }
            }
            dp[i][0] = flag;
        }
        for(int i=1;i<=n;i++){
            for(int j=1;j<=m;j++){
                if(s1.charAt(i-1)==s2.charAt(j-1) || s1.charAt(i-1)=='?'){
                    dp[i][j] = dp[i-1][j-1];
                }else if(s1.charAt(i-1)=='*'){
                    dp[i][j] = dp[i-1][j] || dp[i][j-1];
                }else{
                    dp[i][j] = false;
                }
            }
        }
        return dp[n][m];
    }
}