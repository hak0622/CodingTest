import java.util.*;

class Solution {
    public int solution(int[][] board, int[] moves) {
        int answer = 0;
        int n = board.length;
        Stack<Integer>st = new Stack<>();
        
        for(int i=0; i<moves.length; i++){
            int move = moves[i] - 1;
            
            for(int j=0; j<n; j++){
                if(board[j][move] != 0){
                    if(!st.isEmpty() && st.peek() == board[j][move]){
                        board[j][move] = 0;
                        st.pop();
                        answer += 2;
                        break;
                    }
                    st.push(board[j][move]);
                    board[j][move] = 0;
                    break;
                }
            }
            
        }
        return answer;
    }
}