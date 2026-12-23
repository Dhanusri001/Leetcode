class Solution {
    public int partitionString(String s) {
        int n = s.length();
        int count = 1;
        HashSet<Character> set = new HashSet<>();
        for(int i=0;i<n;i++){
            char ch = s.charAt(i);
            if(set.contains(ch)){
                count++;
                set.clear();
            }
            set.add(ch);
        }
        return count;
    }
}