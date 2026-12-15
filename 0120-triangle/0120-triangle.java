class Solution {
    public int minimumTotal(List<List<Integer>> triangle) {
        int n = triangle.size();
        return f(n,triangle);
    }
    public static int f(int n , List<List<Integer>> a){
        int[] front = new int[n];
        for(int j=0;j<n;j++){
            front[j] = a.get(n-1).get(j);
        }
        for(int i=n-2;i>=0;i--){
            int[] temp = new int[n];
            for(int j=i;j>=0;j--){
                int d = a.get(i).get(j) + front[j];
                int dg = a.get(i).get(j) + front[j+1];
                temp[j] = Math.min(d,dg);
            }
            front = temp;
        }
        return front[0];
    }
}