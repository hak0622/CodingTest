import java.util.*;

class Solution {
    public int solution(String[] want, int[] number, String[] discount) {
        HashMap<String,Integer>wanted = new HashMap<>();
        
        int n = discount.length - 10;
        int ans = 0;
        
        for(int i=0; i<want.length; i++){
            wanted.put(want[i],number[i]);
        }
        
        for(int i=0; i<=n; i++){
            HashMap<String,Integer>discounted = new HashMap<>();
            
            for(int j=i; j<i+10; j++){
                discounted.put(discount[j],discounted.getOrDefault(discount[j],0)+1);
            }
            
            if(wanted.equals(discounted)) ans++;
        }
        
        return ans;
    }
}