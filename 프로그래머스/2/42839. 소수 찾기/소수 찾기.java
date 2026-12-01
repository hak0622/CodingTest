import java.util.*;

class Solution {
    boolean[]visited;
    HashSet<Integer>set = new HashSet<>();
    
    public int solution(String numbers) {
        visited = new boolean[numbers.length()];
        dfs(numbers,"");
        
        return set.size();
    }
    
    public void dfs(String numbers, String cur){
        if(!cur.isEmpty()){
            int num = Integer.parseInt(cur);
            
            if(isPrime(num)) set.add(num);
        }
        
        for(int i=0; i<numbers.length(); i++){
            if(visited[i]) continue;
            
            char c = numbers.charAt(i);
            
            visited[i] = true;
            dfs(numbers, cur + c);
            visited[i] = false;
        }
    }
    
    public boolean isPrime(int n){
        if(n < 2) return false;
        
        for(int i=2; i*i<=n; i++){
            if(n % i == 0) return false;
        }
        
        return true;
    }
}