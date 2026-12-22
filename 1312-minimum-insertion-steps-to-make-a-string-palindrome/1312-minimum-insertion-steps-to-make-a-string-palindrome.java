class Solution {
    public int minInsertions(String s) {
        String str = new StringBuilder(s).reverse().toString();
        int len = findSO(s.length(),s,str);
        return s.length()-len;

    }
    public static int findSO(int n, String s1, String s2){
        int[] prev = new int[n+1];
        int[] cur = new int[n+1];
        for(int j=0;j<=n;j++){
            prev[j]=0;
        }
        for(int i=1;i<=n;i++){
            for(int j=1;j<=n;j++){
                if(s1.charAt(i-1)==s2.charAt(j-1)){
                    cur[j]=1+prev[j-1];
                }else{
                    cur[j]=Math.max(prev[j],cur[j-1]);
                }
            }
            prev = cur.clone();
        }
        return prev[n];
    }
}