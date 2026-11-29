import java.util.*;

class Solution {
    boolean[]visited;
    HashSet<Integer>set = new HashSet<>();
    
    public int solution(String numbers) {
        visited = new boolean[numbers.length()];
        int answer = 0;
        
        dfs(numbers,"");
        
        for(int n :set){
            if(isPrime(n)) answer++;
        }
        
        return answer;
    }
    
    public void dfs(String numbers, String cur){
        if(!cur.isEmpty()) set.add(Integer.parseInt(cur));
        
        for(int i=0; i<numbers.length(); i++){
            if(visited[i]) continue;
            
            visited[i] = true;
            dfs(numbers, cur + numbers.charAt(i));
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