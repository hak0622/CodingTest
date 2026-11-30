import java.util.*;

class Solution {
    int[]dx = {-1,1,0,0};
    int[]dy = {0,0,-1,1};
    boolean[][]visited;
    
    public int[] solution(String[] maps) {
        List<Integer>list = new ArrayList<>();
        
        int m = maps.length;
        int n = maps[0].length();
        
        visited = new boolean[m][n];
        
        for(int i=0; i<m; i++){
            for(int j=0; j<n; j++){
                if(maps[i].charAt(j) == 'X' || visited[i][j]) continue;
                
                Queue<int[]>q = new LinkedList<>();
                q.add(new int[]{i,j});
                visited[i][j] = true;
                
                int sum = 0;
                
                while(!q.isEmpty()){
                    int[]cur = q.poll();
                    
                    int x = cur[0];
                    int y = cur[1];
                    
                    sum += maps[x].charAt(y) - '0';
                    
                    for(int d=0; d<4; d++){
                        int nx = x + dx[d];
                        int ny = y + dy[d];
                        
                        if(nx >= 0 && nx < m && ny >= 0 && ny < n && !visited[nx][ny] && maps[nx].charAt(ny) != 'X'){
                            q.add(new int[]{nx,ny});
                            visited[nx][ny] = true;
                        }
                    }
                }
                list.add(sum);
            }
        }
        
        if(list.isEmpty()) return new int[]{-1};
        
        Collections.sort(list);
        
        return list.stream().mapToInt(i->i).toArray();
    }
}