class Solution {
    int solution(int[][] land) {
        int m = land.length;
        int n = land[0].length;
        
        int answer = 0;
        
        int[][]score = new int[m][n];
        
        for(int i=0; i<n; i++){
            score[0][i] = land[0][i];
        }
        
        for(int i=1; i<m; i++){
            for(int j=0; j<n; j++){
                for(int k=0; k<n; k++){
                    if(j == k) continue;
                    
                    score[i][j] = Math.max(score[i][j], score[i-1][k] + land[i][j]);
                }
            }
        }
        
        for(int i=0; i<n; i++){
            answer = Math.max(answer, score[m-1][i]);
        }
        
        return answer;
    }
}