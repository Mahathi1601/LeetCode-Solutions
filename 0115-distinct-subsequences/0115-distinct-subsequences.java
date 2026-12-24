class Solution {
    public int numDistinct(String s, String t) {
        int n = s.length();
        int m = t.length();
        return countSO(s,t,n,m);
    }
    public static int countSO(String s , String t, int n, int m){
        int[] prev = new int[m+1];
        int[] cur = new int[m+1];
        prev[0] = 1;
        for(int i=1;i<=n;i++){
            cur[0] = 1;
            for(int j=1;j<=m;j++){
                if(s.charAt(i-1)==t.charAt(j-1)){
                    cur[j] = prev[j-1]+prev[j];
                }else{
                    cur[j] = prev[j];
                }
            }
            prev = cur.clone();
        }
        return prev[m];
    }
}