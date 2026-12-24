class Solution {
    public boolean isMatch(String s, String p) {
        int m = s.length();
        int n = p.length();
        //System.out.println(compareR(s,p,n,m));
        Boolean[][] dp = new Boolean[n+1][m+1];
        return compareR(p,s,n,m,dp);
    }
    public static boolean compareR(String s1, String s2 , int n , int m, Boolean[][] dp){
        boolean[] prev = new boolean[m+1];
        boolean[] cur = new boolean[m+1];
        prev[0] = true;
        for(int i=1;i<=n;i++){
            cur[0] = true;
            for(int x=1;x<=i;x++){
                if(s1.charAt(x-1)!='*'){
                    cur[0] = false;
                    break;
                }
            }
            for(int j=1;j<=m;j++){
                if(s1.charAt(i-1)==s2.charAt(j-1) || s1.charAt(i-1)=='?'){
                    cur[j] = prev[j-1];
                }else if(s1.charAt(i-1)=='*'){
                    cur[j] = prev[j] || cur[j-1];
                }else{
                    cur[j] = false;
                }
            }
            prev = cur.clone();
            cur = new boolean[m+1];
        }
        return prev[m];
    }
}