class Solution {
    char[]arr = {'A','E','I','O','U'};
    int answer = 0;
    int cnt = 0;
    
    public int solution(String word) {
        dfs(word,"");
        
        return answer;
    }
    
    public void dfs(String word, String cur){
        if(!cur.isEmpty()){
            cnt++;
            
            if(cur.equals(word)){
                answer = cnt;
                return;
            }
        }
        
        if(cur.length() == 5) return;
        
        for(int i=0; i<arr.length; i++){
            dfs(word,cur+arr[i]);
        }
    }
}