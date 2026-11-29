import java.util.*;

class Solution {
    public int solution(int bridge_length, int weight, int[] truck_weights) {
        Queue<Integer>q = new LinkedList<>();
        int time = 0;
        int total_weight = 0;
        
        for(int i=0; i<bridge_length; i++){
            q.add(0);
        }
        
        for(int i=0; i<truck_weights.length; i++){
            int cur_weight = truck_weights[i];
            
            while(true){
                time++;
                
                total_weight = total_weight - q.poll();
                
                if(cur_weight + total_weight <= weight){
                    q.add(cur_weight);
                    total_weight = total_weight + cur_weight;
                    break;
                }else{
                    q.add(0);
                }
            }
        }
        return time + bridge_length;
    }
}