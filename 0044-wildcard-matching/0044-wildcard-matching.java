class Solution {
    public boolean isMatch(String s, String p) {
        int m = s.length();
        int n = p.length();
        //System.out.println(compareR(s,p,n,m));
        Boolean[][] dp = new Boolean[n][m];
        for(int i=0;i<n;i++){
            Arrays.fill(dp[i],null);
        }
        return compareR(p,s,n-1,m-1,dp);
    }
    public static boolean compareR(String s1, String s2 , int i , int j, Boolean[][] dp){
        if(i<0 && j<0){
            return true;
        }
        if(i<0 && j>=0){
            return false;
        }
        if(j<0 && i>=0){
            for(int x=0;x<=i;x++){
                if(s1.charAt(x)!='*'){
                    return false;
                }
            }
            return true;
        }
        if(dp[i][j]!=null){
            return  dp[i][j];
        }
        if(s1.charAt(i)==s2.charAt(j) || s1.charAt(i)=='?'){
            return dp[i][j] = compareR(s1,s2,i-1,j-1,dp);
        }
        if(s1.charAt(i)=='*'){
            return  dp[i][j] = compareR(s1,s2,i-1,j,dp)||compareR(s1,s2,i,j-1,dp);
        }
        return  dp[i][j] = false;

    }
}