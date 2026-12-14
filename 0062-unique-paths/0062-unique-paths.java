class Solution {
    public int uniquePaths(int m, int n) {
        int[][] dp = new int[m][n];
        for(int i=0;i<m;i++){
            Arrays.fill(dp[i],-1);
        }
        return f(m-1,n-1,dp);
    }
    public static int f(int m, int n, int[][] dp){
        int[] prev = new int[n+1];
        for(int i=0;i<=m;i++){
            int[] temp = new int[n+1];
            for(int j=0;j<=n;j++){
                if(i==0 && j==0){
                    temp[j] = 1;
                }else{
                    int up = 0;
                    int left = 0;
                    if(i>0){
                        up = prev[j];
                    }
                    if(j>0){
                        left = temp[j-1];
                    }
                    temp[j] = up+left;
                }
            }
            prev = temp;
        }
        return prev[n];
    } 
}