class Solution {
    public int[] arrayRankTransform(int[] arr) {
        int[] sort = arr.clone();
        Arrays.sort(sort);
        int n = arr.length;
        int[] rank = new int[n];
        int r=1;
        HashMap<Integer,Integer> map = new HashMap<>();
        for(int i=0;i<arr.length;i++){
            if(map.containsKey(sort[i])){
                continue;
            }
            map.put(sort[i],r);
            r++;
        }
        for(int i=0;i<n;i++){
            rank[i] = map.get(arr[i]);
        }
        return rank;
    }
}