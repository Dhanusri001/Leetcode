
import java.util.*;

class Solution {
    public int[] relativeSortArray(int[] arr1, int[] arr2) {
        int n1 = arr1.length;
        int n2 = arr2.length;
        HashMap<Integer, Integer> map = new HashMap<>();
        for (int num : arr2) {
            map.put(num, map.getOrDefault(num, 0) + 1);
        }
        int[] arr = new int[n1];
        int k = 0;
        for(int i=0;i<n2;i++){
            for(int j=0;j<n1;j++){
                if(arr2[i] == arr1[j]){
                    arr[k++] = arr1[j];
                }
            }
        }
        int[] rem = new int[n1-k];
        int p=0;
        for(int val:arr1){
            if(!map.containsKey(val)){
                rem[p++] = val;
            }
        }
        Arrays.sort(rem);
        for(int i=0;i<rem.length;i++){
            arr[k++] = rem[i];
        }
        return arr;
    }
}
