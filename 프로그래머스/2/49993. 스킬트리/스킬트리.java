class Solution {
    public int solution(String skill, String[] skill_trees) {
        int answer = 0;
        
        for(int i=0; i<skill_trees.length; i++){
            StringBuilder sb = new StringBuilder();
            
            for(int j=0; j<skill_trees[i].length(); j++){
                char c = skill_trees[i].charAt(j);
                
                if(skill.contains(String.valueOf(c))){
                    sb.append(c);
                }
            }
            
            if(skill.startsWith(sb.toString())) answer++;
        }
        return answer;
    }
}