import java.util.*;

class Solution {
    int[]dx = {-1,1,0,0};
    int[]dy = {0,0,-1,1}; 
    
    public int[] solution(String[] park, String[] routes) {
        int m = park.length;
        int n = park[0].length();
        
        int x = 0;
        int y = 0;
        
        for(int i=0; i<m; i++){
            for(int j=0; j<n; j++){
                if(park[i].charAt(j) == 'S'){
                    x = i;
                    y = j;
                }
            }
        }
        
        Queue<int[]>q = new LinkedList<>();
        q.add(new int[]{x,y});
        
        for(int i=0; i<routes.length; i++){
            String[]s = routes[i].split(" ");
            
            String dir = s[0];
            int dist = Integer.parseInt(s[1]);
            
            boolean check = false;
            int d = 0;
            
            int nx = x;
            int ny = y;
            
            if(dir.equals("N")) d=0;
            else if(dir.equals("S")) d=1;
            else if(dir.equals("W")) d=2;
            else d=3;
            
            for(int j=0; j<dist; j++){
                nx = nx + dx[d];
                ny = ny + dy[d];
                
                if(nx >= 0 && nx < m && ny >= 0 && ny < n && park[nx].charAt(ny) != 'X'){
                    check = true;
                }else{
                    check = false;
                    break;
                }
            }
            
            if(check){
                x = nx;
                y = ny;
            }
        }
        
        return new int[]{x,y};
    }
}