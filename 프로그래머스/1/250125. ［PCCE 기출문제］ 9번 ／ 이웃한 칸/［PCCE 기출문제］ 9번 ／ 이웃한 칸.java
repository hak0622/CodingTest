class Solution {
    int[]dx = {-1,1,0,0};
    int[]dy = {0,0,-1,1};
    
    public int solution(String[][] board, int h, int w) {
        int m = board.length;
        int n = board[0].length;
        
        int answer = 0;
        
        String original = board[h][w];
        
        for(int d=0; d<4; d++){
            int nx = h + dx[d];
            int ny = w + dy[d];
            
            if(nx >= 0 && nx < m && ny >= 0 && ny < n){
                if(board[nx][ny].equals(original)) answer++;
            }
        }
        
        return answer;
    }
}