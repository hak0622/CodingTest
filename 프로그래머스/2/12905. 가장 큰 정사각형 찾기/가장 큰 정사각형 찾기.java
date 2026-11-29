class Solution {
    public int solution(int [][]board) {
        int answer = 0;
        int m = board.length;
        int n = board[0].length;
        
        for(int i=0; i<m; i++){
            for(int j=0; j<n; j++){
                if(i > 0 && j > 0 && board[i][j] == 1){
                    board[i][j] = Math.min(Math.min(board[i-1][j],board[i][j-1]),board[i-1][j-1]) + 1;
                }
                answer = Math.max(answer , board[i][j]);
            }
        }
        
        return answer * answer;
    }
}