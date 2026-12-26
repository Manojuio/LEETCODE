class Solution {
    public int calculateScore(String word, String chars, int[] limits) {
        int[] f = new int[26];
        for(char c:word.toCharArray()){
            f[c-'a']++;
        }
        int ans = 0;
        for(int i = 0;i<chars.length();i++){
            if(f[chars.charAt(i)-'a']>=limits[i]){
                ans += limits[i];
            }
            else{
                ans +=f[chars.charAt(i)-'a'];
            }
        }
        return ans;
    }
}