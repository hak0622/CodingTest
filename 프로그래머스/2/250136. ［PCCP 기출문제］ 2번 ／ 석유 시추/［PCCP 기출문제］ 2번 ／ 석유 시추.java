import java.util.*;
class Solution {
    int[]dx = {-1,1,0,0};
    int[]dy = {0,0,-1,1};
    
    public int solution(int[][] land) {
        int m = land.length; 
        int n = land[0].length; 
        
        boolean[][]visited = new boolean[m][n];
        int[]oil = new int[n];
        
        int answer = 0;
        
        for(int i=0; i<n; i++){
            for(int j=0; j<m; j++){
                if(land[j][i] == 1 && !visited[j][i]){
                    Queue<int[]>q = new LinkedList<>();
                    q.add(new int[]{j,i});
                    visited[j][i] = true;
                    
                    HashSet<Integer>set = new HashSet<>();
                    
                    int cnt = 0;
                    
                    while(!q.isEmpty()){
                        int[]cur = q.poll();
                        
                        int x = cur[0];
                        int y = cur[1];
                        
                        cnt++;
                        set.add(y);
                        
                        for(int d=0; d<4; d++){
                            int nx = x + dx[d];
                            int ny = y + dy[d];
                            
                            if(nx >= 0 && nx < m && ny >= 0 && ny < n && !visited[nx][ny] && land[nx][ny] == 1){
                                q.add(new int[]{nx,ny});
                                visited[nx][ny] = true;
                            }
                        }
                    }
                    
                    for(int col : set){
                        oil[col] += cnt;
                    }
                }
            }
        }
        
        for(int i=0; i<n; i++){
            answer = Math.max(answer, oil[i]);
        }
        
        return answer;
    }
}