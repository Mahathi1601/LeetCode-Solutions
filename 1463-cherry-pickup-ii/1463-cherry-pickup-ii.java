class Solution {
    public int cherryPickup(int[][] grid) {
        int n = grid.length;
        int m = grid[0].length;
        int[][][] dp = new int[n][m][m];
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                Arrays.fill(dp[i][j],-1);
            }
        }
        return pickM(0,0,m-1,grid,n,m,dp);
    }
    public static int pickM(int i, int j1, int j2, int[][] a, int n, int m, int[][][] dp){
        if(j1<0 || j1>=m || j2<0 || j2>=m){
            return (int)-1e8;
        }
        if(i==n-1){
            if(j1==j2){
                return a[i][j1];
            }else{
                return a[i][j1]+a[i][j2];
            }
        }
        if(dp[i][j1][j2]!=-1){
            return dp[i][j1][j2];
        }
        int maxi = (int)-1e8;
        for(int d1=-1;d1<2;d1++){
            for(int d2=-1;d2<2;d2++){
                if(j1==j2){
                    maxi = Math.max(maxi,a[i][j1]+pickM(i+1,j1+d1,j2+d2,a,n,m,dp));
                }else{
                    maxi = Math.max(maxi,a[i][j1]+a[i][j2]+pickM(i+1,j1+d1,j2+d2,a,n,m,dp));
                }
            }
        }
        dp[i][j1][j2] = maxi;
        return dp[i][j1][j2];
    }
}