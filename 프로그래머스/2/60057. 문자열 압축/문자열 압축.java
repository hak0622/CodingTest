class Solution {
    public int solution(String s) {
        int answer = s.length();
        
        for(int i=1; i<=s.length()/2; i++){
            StringBuilder sb = new StringBuilder();
            
            String prev = s.substring(0,i);
            int cnt = 0;
            
            for(int j=0; j<s.length(); j=j+i){
                String cur = s.substring(j, Math.min(j+i,s.length()));
                
                if(prev.equals(cur)){
                    cnt++;
                }else{
                    if(cnt > 1){
                        sb.append(cnt);
                    }
                    sb.append(prev);
                    
                    prev = cur;
                    cnt = 1;
                }
            }
            
            if(cnt > 1) sb.append(cnt);
            
            sb.append(prev);
            
            answer = Math.min(answer, sb.length());
        }
        return answer;
    }
}