class Solution {
    public int solution(int[][] sizes) {
        int max1 = Integer.MIN_VALUE;
        int max2 = Integer.MIN_VALUE;
        
        for(int i=0; i<sizes.length; i++){
            int width = sizes[i][0];
            int height = sizes[i][1];
            
            sizes[i][0] = Math.max(width,height);
            sizes[i][1] = Math.min(width,height);
        }
        
        for(int i=0; i<sizes.length; i++){
            max1 = Math.max(max1, sizes[i][0]);
            max2 = Math.max(max2, sizes[i][1]);
        }
        
        return max1 * max2;
    }
}