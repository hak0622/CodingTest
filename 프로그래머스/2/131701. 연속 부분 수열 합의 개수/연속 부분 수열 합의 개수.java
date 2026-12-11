import java.util.*;

class Solution {
    public int solution(int[] elements) {
        int n = elements.length;
        int[]arr = new int[n * 2];
        
        HashSet<Integer>set = new HashSet<>();
        
        for(int i=0; i<n; i++){
            arr[i] = elements[i];
            arr[i + n] = elements[i];
        }
        
        
        for(int i=0; i<n; i++){
            int sum = 0;
            
            for(int j=i; j<i+n; j++){
                sum += arr[j];
                set.add(sum);
            }
        }
        
        return set.size();
    }
}