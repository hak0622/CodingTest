class Solution {
    public String solution(String[] cards1, String[] cards2, String[] goal) {
        int cardIdx1 = 0;
        int cardIdx2 = 0;
        int goalIdx = 0;
        
        while(goalIdx < goal.length){
            if(cardIdx1 < cards1.length && cards1[cardIdx1].equals(goal[goalIdx])){
                cardIdx1++;
                goalIdx++;
            }else if(cardIdx2 < cards2.length && cards2[cardIdx2].equals(goal[goalIdx])){
                cardIdx2++;
                goalIdx++;
            }else{
                return "No";
            }
        }
        
        return "Yes";
    }
}