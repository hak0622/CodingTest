class Solution {
    int[]parent;
    int answer = 0;
    
    public int solution(int n, int[][] computers) {
        parent = new int[n];
        
        for(int i=0; i<n; i++){
            parent[i] = i;
        }
        
        for(int i=0; i<computers.length; i++){
            for(int j=i+1; j<computers.length; j++){
                if(computers[i][j] == 1) union(i,j);
            }
        }
        
        for(int i=0; i<n; i++){
            if(parent[i] == i) answer++;
        }
        
        return answer;
    }
    
    public void union(int a, int b){
        a = find(a);
        b = find(b);
        
        if(a != b) parent[b] = a;
    }
    
    public int find(int a){
        if(parent[a] == a) return a;
        
        return parent[a] = find(parent[a]);
    }
}