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
        return pickT(grid,n,m);
    }
    public static int pickT(int[][] a, int n, int m){
        int[][] front = new int[m][m];
        int[][] cur = new int[m][m];
        for(int j1=0;j1<m;j1++){
            for(int j2=0;j2<m;j2++){
                if(j1==j2){
                    front[j1][j2] = a[n-1][j1];
                }else{
                    front[j1][j2] = a[n-1][j1]+a[n-1][j2];
                }
            }
        }
        for(int i=n-2;i>=0;i--){
            for(int j1=0;j1<m;j1++){
                for(int j2=0;j2<m;j2++){
                    int maxi = (int)-1e8;
                    for(int d1=-1;d1<2;d1++){
                        for(int d2=-1;d2<2;d2++){
                            int val = 0;
                            if(j1==j2){
                                val = a[i][j1];
                            }else{
                                val = a[i][j1]+a[i][j2];
                            }
                            if(j1+d1>=0 && j1+d1<m && j2+d2>=0 && j2+d2<m){
                                val += front[j1+d1][j2+d2];
                            }else{
                                val += (int)-1e8;
                            }
                            maxi = Math.max(maxi,val);
                        }
                    }
                    cur[j1][j2] = maxi;
                }
            }
            int[][] temp = front;
            front = cur;
            cur = temp;
        }
        return front[0][m-1];
    }
}