class Solution {
    public String solution(String new_id) {
        StringBuilder sb = new StringBuilder();
        
        new_id = new_id.toLowerCase();
        
        for(int i=0; i<new_id.length(); i++){
            char c = new_id.charAt(i);
            
            if(Character.isLetter(c) || Character.isDigit(c) || c == '-' || c == '_' || c == '.'){
                sb.append(c);
            }
        }
        
        new_id = sb.toString();
        sb = new StringBuilder();
        
        for(int i=0; i<new_id.length(); i++){
            char c = new_id.charAt(i);
            
            if(c == '.' && sb.length() > 0 && sb.charAt(sb.length()-1)== '.') continue;
            
            sb.append(c);
            
        }
        
        new_id = sb.toString();
        
        if(new_id.startsWith(".")) new_id = new_id.substring(1);
        
        if(new_id.endsWith(".")) new_id = new_id.substring(0,new_id.length()-1);
        
        if(new_id.isEmpty()) new_id = "a";
        
        if(new_id.length() >= 16){
            new_id = new_id.substring(0,15);
            
            if(new_id.endsWith(".")){
                new_id = new_id.substring(0,new_id.length()-1);
            }
        }
        
        while(new_id.length()<3){
            new_id += new_id.charAt(new_id.length()-1);
        }
        
        return new_id;
    }
}