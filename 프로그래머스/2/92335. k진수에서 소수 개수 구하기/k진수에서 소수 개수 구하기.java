class Solution {
    public int solution(int n, int k) {
        int answer = 0;
        String s = Integer.toString(n,k);
        String[]arr = s.split("0");
        
        for(int i=0; i<arr.length; i++){
            if(arr[i].isEmpty()) continue;
            
            if(isPrime(Long.parseLong(arr[i]))) answer++;
        }
        
        return answer;
    }
    
    public boolean isPrime(long n){
        if(n < 2) return false;
        
        for(long i=2; i*i<=n; i++){
            if(n % i == 0) return false;
        }
        
        return true;
    }
}