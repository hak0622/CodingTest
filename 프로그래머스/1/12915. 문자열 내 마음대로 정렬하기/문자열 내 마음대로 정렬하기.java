import java.util.*;

class Solution {
    public String[] solution(String[] strings, int n) {
        String[] arr = new String[strings.length];
        
        for(int i=0; i<arr.length; i++){
            char c = strings[i].charAt(n);
            arr[i] = c + strings[i];
        }
        
        Arrays.sort(arr);
        
        for(int i=0; i<arr.length; i++){
            arr[i] = arr[i].substring(1);
        }
        
        return arr;
    }
}