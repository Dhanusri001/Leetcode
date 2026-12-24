class Solution {
    public int maxVowels(String s, int k) {
        int n = s.length();
        int l=0;
        int r=0;
        int count = 0;
        int max = 0;
        for(r=0;r<n;r++){
            if(isVowel(s.charAt(r))){
                count++;
            }
            if(r-l+1>k){
                if(isVowel(s.charAt(l))){
                    count--;
                }
                l++;
            }
            max = Math.max(max,count);
        }
        return max;
    }

    public boolean isVowel(char ch){
        if(ch == 'a' || ch=='e' || ch == 'i' || ch=='o' || ch=='u'){
            return true;
        }else{
            return false;
        }
    }
}