import java.util.*;

class Solution {
    public int[][] solution(int[][] data, String ext, int val_ext, String sort_by) {
        List<int[]>list = new ArrayList<>();
        
        String[]types = {"code","date","maximum","remain"};
        
        int extIdx = 0;
        int sortIdx = 0;
        
        for(int i=0; i<types.length; i++){
            if(types[i].equals(ext)) extIdx = i;
            
            if(types[i].equals(sort_by)) sortIdx = i;
        }
        
        for(int i=0; i<data.length; i++){
            if(data[i][extIdx] < val_ext) list.add(data[i]);
        }
        
        final int idx = sortIdx;
        
        Collections.sort(list,(a,b)->a[idx]-b[idx]);
        
        return list.toArray(new int[list.size()][]);
    }
}