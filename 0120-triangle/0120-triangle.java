class Solution {
    public int minimumTotal(List<List<Integer>> triangle) {
        int n = triangle.size();
        //int m = triangle.get(n-1).size();
        int[][] dp = new int[n][n];
        for(int i=0;i<n;i++){
            Arrays.fill(dp[i],-1);
        }
        return f(n,triangle,dp);
    }
    public static int f(int n , List<List<Integer>> a, int[][] dp){
        for(int j=0;j<n;j++){
            dp[n-1][j] = a.get(n-1).get(j);
        }
        for(int i=n-2;i>=0;i--){
            for(int j=i;j>=0;j--){
                int d = a.get(i).get(j) + dp[i+1][j];
                int dg = a.get(i).get(j) + dp[i+1][j+1];
                dp[i][j] = Math.min(d,dg);
            }
        }
        return dp[0][0];
    }
}