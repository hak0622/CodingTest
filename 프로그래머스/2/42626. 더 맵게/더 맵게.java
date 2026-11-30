import java.util.*;

class Solution {
    public int solution(int[] scoville, int K) {
        PriorityQueue<Integer>pq = new PriorityQueue<>();
        int answer = 0;
        
        for(int s : scoville){
            pq.add(s);
        }
        
        while(pq.size() > 1 && pq.peek() < K){
            int s1 = pq.poll();
            int s2 = pq.poll();
            
            int newS = s1 + s2 * 2;
            
            pq.add(newS);
            answer++;
        }
        
        if(pq.peek() < K) return -1;
        
        return answer;
    }
}