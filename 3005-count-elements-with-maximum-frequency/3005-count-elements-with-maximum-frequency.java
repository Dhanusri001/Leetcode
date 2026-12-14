class Solution {
    public int maxFrequencyElements(int[] nums) {
        HashMap<Integer,Integer> map = new HashMap<>();
        for(int num : nums){
            map.put(num,map.getOrDefault(num,0)+1);
        }
        int max = Integer.MIN_VALUE;
        for(int num:nums){
            max = Math.max(max,map.get(num));
        }
        int count=0;
        for(int num:nums){
            if(map.get(num)==max){
                count++;
            }
        }
        return count;
    }
}