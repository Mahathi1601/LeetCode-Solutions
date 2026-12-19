class Solution {
    public boolean isPrefixString(String s, String[] words) {
        int idx=0;
        for(String str : words){
            if(!s.startsWith(str,idx)){
                return false;
            }
            idx += str.length();
            if(idx==s.length()){
                return true;
            }
        }
        return false;
    }
}