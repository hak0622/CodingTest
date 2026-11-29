import java.util.*;

class Solution {
    public int[] solution(int[] progresses, int[] speeds) {
        Stack<Integer>st = new Stack<>();
        List<Integer>list = new ArrayList<>();
        int cnt = 0;
        
        for(int i=0; i<progresses.length; i++){
            int day = (int)Math.ceil((100 - progresses[i]) / (double)speeds[i]);
            
            if(!st.isEmpty() && st.peek() < day){
                st.pop();
                st.push(day);
                list.add(cnt);
                cnt = 1;
            }else if(!st.isEmpty() && st.peek() > day){
                cnt++;
            }else{
                st.push(day);
                cnt++;
            }
        }
        
        if(!st.isEmpty()) list.add(cnt);
        
        return list.stream().mapToInt(i->i).toArray();
    }
}