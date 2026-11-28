import java.util.*;

class Solution {
    public int[] solution(String[] genres, int[] plays) {
        HashMap<String,ArrayList<Integer>>map = new HashMap<>();
        HashMap<String,Integer>total = new HashMap<>();
        ArrayList<Integer> answer = new ArrayList<>();
        
        for(int i=0; i<genres.length; i++){
            total.put(genres[i],total.getOrDefault(genres[i],0) + plays[i]);
        }
        
        for(int i=0; i<genres.length; i++){
            if(!map.containsKey(genres[i])){
                map.put(genres[i], new ArrayList<>());
            }
            
            map.get(genres[i]).add(i);
        }
        
        ArrayList<String>genreList = new ArrayList<>(total.keySet());
        genreList.sort((a,b) -> total.get(b) - total.get(a));
        
        for(String genre : genreList){
            ArrayList<Integer>list = map.get(genre);
            
            list.sort((a,b)->{
                if(plays[a] == plays[b]) return a - b;
                
                return plays[b] - plays[a];
            });
            
            for(int i=0; i<Math.min(2,list.size()); i++){
                answer.add(list.get(i));
            }
        }
        
        int[]result = new int[answer.size()];
        
        for(int i=0; i<answer.size(); i++){
            result[i] = answer.get(i);
        }
        
        return result;
    }
}