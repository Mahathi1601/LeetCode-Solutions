class Solution {
    public long appealSum(String s) {
        long cnt = 0;
        long sum = 0;
        int[] prev = new int[26];
        Arrays.fill(prev, -1);
         for (int i = 0; i < s.length(); i++) {
            int x = s.charAt(i) - 'a';
            sum += i - prev[x];
            cnt += sum;
            prev[x] = i;
        }
        
        // long cnt = 0;
        // for (int a=0;a<s.length();a++) {
        //     for (int b=a+1;b<=s.length();b++) {
        //         String str = s.substring(a,b);
        //         long distinct = str.chars().distinct().count();
        //         //cnt += set.size();
        //         cnt+=distinct;
        //     }
        // }
        return cnt;
    }
}