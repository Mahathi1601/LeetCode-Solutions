class Solution {
    public int bulbSwitch(int n) {
        return (int)(Math.sqrt(n));
        // boolean[] arr = new boolean[n];
        // for(int i=1;i<=n;i++){
        //     for(int j=i;j<=n;j=j+i){
        //         arr[j-1]=!arr[j-1];
        //     }
        // }
        // int cnt = 0;
        // for(int i=0;i<n;i++){
        //     if(arr[i]==true){
        //         cnt+=1;
        //     }
        // }
        // return cnt;
    }
}