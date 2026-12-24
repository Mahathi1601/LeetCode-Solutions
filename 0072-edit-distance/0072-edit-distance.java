class Solution {
    public int minDistance(String word1, String word2) {
        int n = word1.length();
        int m = word2.length();
        return countT(word1,word2,n,m);
    }
    public static int countT(String s1, String s2, int n, int m){
        int[] prev = new int[m+1];
        int[] cur = new int[m+1];
        for(int j=0;j<=m;j++){
            prev[j]=j;
        }
        for(int i=1;i<=n;i++){
            cur[0] = i;
            for(int j=1;j<=m;j++){
                if(s1.charAt(i-1)==s2.charAt(j-1)){
                    cur[j] = 0 + prev[j-1];
                }else{
                    cur[j] = Math.min(1+cur[j-1],Math.min(1+prev[j],1+prev[j-1]));
                }
            }
            prev = cur.clone();
        }
        return prev[m];
    }
}