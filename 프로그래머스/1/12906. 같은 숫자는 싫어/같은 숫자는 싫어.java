import java.util.*;

public class Solution {
    public int[] solution(int []arr) {
        List<Integer>list = new ArrayList<>();
        Stack<Integer>st = new Stack<>();
        
        for(int i=0; i<arr.length; i++){
            if(!st.isEmpty() && st.peek() == arr[i]) continue;
            st.push(arr[i]);
            list.add(arr[i]);
        }
        
        return list.stream().mapToInt(i->i).toArray();
    }
}