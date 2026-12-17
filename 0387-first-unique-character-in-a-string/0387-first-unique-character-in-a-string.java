class Solution {
     char ch ;
    public int firstUniqChar(String s) {
        LinkedHashMap<Character,Integer> mp = new LinkedHashMap<>();
        int n = s.length();
        for(int i = 0;i<n;i++){
            if(mp.containsKey(s.charAt(i))){
                mp.put(s.charAt(i),mp.get(s.charAt(i))+1);
            }
            else{
                mp.put(s.charAt(i),1);
            }
        }
       
        for(char c:mp.keySet()){
            if(mp.get(c)==1){
                    ch = c;
                    break;
            }
        }
        for(int i =0;i<n;i++){
            if(ch==s.charAt(i)){
                return i;
            }
        }
        return -1;
    }
}