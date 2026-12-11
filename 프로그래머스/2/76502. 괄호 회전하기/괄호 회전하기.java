import java.util.*;

class Solution {
    public int solution(String s) {
        int answer = 0;
        int n = s.length();
        
        for(int i=0; i<n; i++){
            Stack<Character>st = new Stack<>();
            boolean check = true;
            
            for(int j=i; j<i+n; j++){
                char c = s.charAt(j % n);
                
                if(st.isEmpty() && (c == ')' || c == ']' || c == '}')) {
                    check = false;
                    break;
                }else if(!st.isEmpty() && ((st.peek() == '(' && c == ')') || (st.peek() == '[' && c == ']') || (st.peek() == '{' && c == '}'))){
                    st.pop();
                }else{
                    st.push(c);
                }
            }
            
            if(st.isEmpty() && check) answer++;
            
        }
        return answer;
    }
}