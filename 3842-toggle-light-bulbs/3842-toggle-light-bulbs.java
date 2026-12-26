class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        List<Integer> list = new ArrayList<>();
        boolean[] arr = new boolean[101];
        Arrays.fill(arr,false);
        for(int i=0;i<bulbs.size();i++){
            arr[bulbs.get(i)] = !arr[bulbs.get(i)];
        }
        for(int i=0;i<=100;i++) {
            if(arr[i]){
                list.add(i);
            }
        }
        return list;
    }
}

