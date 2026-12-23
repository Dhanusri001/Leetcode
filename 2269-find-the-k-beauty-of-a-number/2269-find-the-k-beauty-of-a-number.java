class Solution {
    public int divisorSubstrings(int num, int k) {
        StringBuilder nums = new StringBuilder(String.valueOf(num));
        StringBuilder sb = new StringBuilder();
        int n = nums.length();
        int count = 0;
        for(int i=0;i<=n-k;i++){
            sb.setLength(0);
            for(int j=i;j<=i+k-1;j++){
                sb.append(nums.charAt(j));
            }
            int div = Integer.parseInt(sb.toString());
            if(div!=0 && num%div == 0){
                count++;
            }
        }
        return count;
    }
}