class Solution {
    public int minDeletion(String s, int k) {
        HashMap<Character,Integer> map = new HashMap<>();
        for(int i=0;i<s.length();i++){
            char x = s.charAt(i);
            map.put(x,map.getOrDefault(x,0)+1);
        }
        ArrayList<Integer> list = new ArrayList<>(map.values());
        Collections.sort(list);
        int n = list.size();
        int d = n-k;
        if(d<=0){
            return 0;
        }
        int sum =0;
        for(int i=0;i<d;i++){
            sum+=list.get(i);
        }
        return sum;
    }
}