class Solution {
    boolean[]visited;
    int answer = Integer.MAX_VALUE;
    
    public int solution(String begin, String target, String[] words) {
        visited = new boolean[words.length];
        dfs(begin, target, words, 0);
        
        if(answer == Integer.MAX_VALUE) return 0;
        
        return answer;
    }
    
    public void dfs(String begin, String target, String[]words, int cnt){
        if(begin.equals(target)){
            answer = Math.min(answer, cnt);
            return;
        }
        
        for(int i=0; i<words.length; i++){
            if(visited[i]) continue;
            
            if(check(begin, words[i])){
                visited[i] = true;
                dfs(words[i], target, words, cnt+1);
                visited[i] = false;
            }
        }
    }
    
    public boolean check(String a, String b){
        int cnt = 0;
        
        for(int i=0; i<a.length(); i++){
            char c1 = a.charAt(i);
            char c2 = b.charAt(i);
            
            if(c1 != c2) cnt++;
        }
        
        return cnt == 1 ? true : false;
    }
}