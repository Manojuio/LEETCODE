class Solution {
    public int maxVowels(String s, int k) {
        int n = s.length();
        int ans = 0;
        for(int i=0;i<k;i++){
            if(isvo(s.charAt(i))){
                ans ++;
            }
            
        }
        int cnt = ans;
          for(int i=k;i<n;i++){
            if(isvo(s.charAt(i))){
                ans++;
            }
            if(isvo(s.charAt(i-k))){
                ans--;
            }
            cnt = Math.max(ans,cnt);
        }
        return cnt;
        
    }
     public boolean isvo(char c) {
        return c == 'a' || c == 'e' || c == 'i' || c == 'o' || c == 'u' ||
               c == 'A' || c == 'E' || c == 'I' || c == 'O' || c == 'U';
    }
}