class Solution {
    int cnt = 0;
    int answer = 0;
    char[]arr = {'A','E','I','O','U'};
    
    public int solution(String word) {
        dfs("", word);
        return answer;
    }
    
    public void dfs(String cur, String word){
        if(cur.equals(word)){
            answer = cnt;
            return;
        }
        
        if(cur.length() == 5) return;
        
        for(int i=0; i<arr.length; i++){
            cnt++;
            dfs(cur + arr[i], word);
        }
    }
}