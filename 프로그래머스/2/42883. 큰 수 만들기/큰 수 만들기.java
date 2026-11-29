import java.util.*;

class Solution {
    public String solution(String number, int k) {
        Stack<Integer>st = new Stack<>();
        StringBuilder sb = new StringBuilder();
        
        for(int i=0; i<number.length(); i++){
            int n = (number.charAt(i)) - '0';
            
            while(k > 0 && !st.isEmpty() && st.peek() < n){
                st.pop();
                k--;
            }
            st.push(n);
        }
        
        while(k > 0){
            st.pop();
            k--;
        }
        
        int size = st.size();
        
        for(int i=0; i<size; i++){
            int n = st.pop();
            
            sb.append(n);
        }
        
        return sb.reverse().toString();
    }
}