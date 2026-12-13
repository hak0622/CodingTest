class Solution {
    public int solution(String s) {
        int ans = 0;
        int same = 0;
        int diff = 0;
        char x = 0;
        
        for(int i=0; i<s.length(); i++){
            if(same == 0 && diff == 0) x = s.charAt(i);
            
            if(s.charAt(i) == x) same++;
            else diff++;
            
            if(same == diff){
                ans++;
                same = 0;
                diff = 0;
            }
        }
        
        if(same != 0 || diff != 0) ans++;
        
        return ans;
    }
}