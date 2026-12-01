import java.util.*;

class Solution {
    public String[] solution(String[] record) {
        HashMap<String,String>map = new HashMap<>();
        List<String>list = new ArrayList<>();
        
        for(int i=0; i<record.length; i++){
            String[]arr = record[i].split(" ");
            
            String move = arr[0];
            String uid = arr[1];
            
            if(move.equals("Enter") || move.equals("Change")){
                String name = arr[2];
                map.put(uid,name);
            }
        }
        
        for(int i=0; i<record.length; i++){
            String[]arr = record[i].split(" ");
            
            String move = arr[0];
            String uid = arr[1];
            String name = map.get(uid);
            
            if(move.equals("Enter")){
                list.add(name + "님이 들어왔습니다.");
            }else if(move.equals("Leave")){
                list.add(name + "님이 나갔습니다.");
            }
        }
        
        return list.toArray(new String[0]);
    }
}