import java.util.*;

class Solution {
    boolean[][]visited;
    int[]dx = {-1,1,0,0};
    int[]dy = {0,0,-1,1};
    
    public int[] solution(String[] maps) {
        List<Integer>list = new ArrayList<>();
        
        int m = maps.length;
        int n = maps[0].length();
        
        visited = new boolean[m][n];
        
        for(int i=0; i<m; i++){
            for(int j=0; j<n; j++){
                if(maps[i].charAt(j) != 'X' && !visited[i][j]){
                    list.add(bfs(maps,i,j));
                }
            }
        }
        
        if(list.isEmpty()) return new int[]{-1};
        
        Collections.sort(list);
        
        return list.stream().mapToInt(i->i).toArray();
    }
    
    public int bfs(String[]maps, int x, int y){
        Queue<int[]>q = new LinkedList<>();
        
        q.add(new int[]{x,y});
        visited[x][y] = true;
        
        int sum = 0;
        
        while(!q.isEmpty()){
            int[]cur = q.poll();
            
            sum = sum + maps[cur[0]].charAt(cur[1]) - '0';
            
            for(int d=0; d<4; d++){
                int nx = cur[0] + dx[d];
                int ny = cur[1] + dy[d];
                
                if(nx >= 0 && nx < maps.length &&  ny >= 0 && ny < maps[0].length() && !visited[nx][ny] && maps[nx].charAt(ny) != 'X'){
                    q.add(new int[]{nx,ny});
                    visited[nx][ny] = true;
                }
            }
        }
        
        return sum;
    }
}