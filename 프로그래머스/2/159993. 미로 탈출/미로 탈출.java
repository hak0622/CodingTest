import java.util.*;

class Solution {
    int[]dx = {-1,1,0,0};
    int[]dy = {0,0,-1,1};
    boolean[][]visited;
    
    public int solution(String[] maps) {
        int m = maps.length;
        int n = maps[0].length();
        
        visited = new boolean[m][n];
        
        int sx = 0;
        int sy = 0;
        
        int ex = 0;
        int ey = 0;
        
        int lx = 0;
        int ly = 0;
        
        for(int i=0; i<m; i++){
            for(int j=0; j<n; j++){
                if(maps[i].charAt(j) == 'S'){
                    sx = i;
                    sy = j;
                }else if(maps[i].charAt(j) == 'E'){
                    ex = i;
                    ey = j;
                }else if(maps[i].charAt(j) == 'L'){
                    lx = i;
                    ly = j;
                }
            }
        }
        
        int dist1 = bfs(maps,sx,sy,lx,ly);
        int dist2 = bfs(maps,lx,ly,ex,ey);
        
        if(dist1 == -1 || dist2 == -1) return -1;
        
        return dist1 + dist2;
    }
    
    public int bfs(String[]maps, int sx, int sy, int ex, int ey){
        int m = maps.length;
        int n = maps[0].length();
        
        visited = new boolean[m][n];
        
        Queue<int[]>q = new LinkedList<>();
        q.add(new int[]{sx,sy,0});
        visited[sx][sy] = true;
        
        while(!q.isEmpty()){
            int[]cur = q.poll();
            
            int x = cur[0];
            int y = cur[1];
            int dist = cur[2];
            
            if(x == ex && y == ey) return dist;
            
            for(int d=0; d<4; d++){
                int nx = x + dx[d];
                int ny = y + dy[d];
                
                if(nx >= 0 && nx < m && ny >= 0 && ny < n && !visited[nx][ny] && maps[nx].charAt(ny) != 'X'){
                    q.add(new int[]{nx,ny,dist+1});
                    visited[nx][ny] = true;
                }
            }
        }
        return -1;
    }
}