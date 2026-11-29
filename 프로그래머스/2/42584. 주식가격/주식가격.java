import java.util.*;

class Solution {
    public int[] solution(int[] prices) {
        Stack<Integer>st = new Stack<>();
        int[]answer = new int[prices.length];
        
        for(int i=0; i<prices.length; i++){
            while(!st.isEmpty() && prices[st.peek()] > prices[i]){
                answer[st.peek()] = i - st.peek();
                st.pop();
            }
            st.push(i);
        }
        
        for(int i=0; i<answer.length; i++){
            if(answer[i] != 0) continue;
            answer[i] = prices.length - i - 1;
        }
        
        return answer;
    }
}