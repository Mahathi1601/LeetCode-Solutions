class Solution {
    public int maximalRectangle(char[][] matrix) {
        int m = matrix.length;
        int n = matrix[0].length;
        int maxArea = 0;
        int[] height = new int[n];
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                if(matrix[i][j]=='1'){
                    height[j]++;
                }else{
                    height[j]=0;
                }
            }
            int area = largestArea(height);
            maxArea = Math.max(maxArea,area);
        }
        return maxArea;
    }
    public static int largestArea(int[] height) {
        int n = height.length;
        int maxArea = 0;
        for(int i=0;i<n;i++){
            int min = Integer.MAX_VALUE;
            for(int j=i;j<n;j++){
                min = Math.min(min,height[j]);
                int area = min*(j-i+1);
                maxArea = Math.max(maxArea,area);
            }
        }
        return maxArea;
    }
}