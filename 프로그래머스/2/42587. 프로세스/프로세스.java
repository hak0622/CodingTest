import java.util.*;

class Solution {
    public int solution(int[] priorities, int location) {
        int answer = 0;
        Queue<int[]>q = new LinkedList<>();
        PriorityQueue<Integer>pq = new PriorityQueue<>(Collections.reverseOrder());
        
        for(int i=0; i<priorities.length; i++){
            q.add(new int[]{priorities[i],i});
            pq.add(priorities[i]);
        }
        
        while(!q.isEmpty()){
            int[]cur = q.poll();
            
            int n = cur[0];
            int idx = cur[1];
            
            if(n < pq.peek()){
                q.add(cur);
            }else{
                pq.poll();
                answer++;
                
                if(idx == location) return answer;
            }
            
        }
        return answer;
    }
}