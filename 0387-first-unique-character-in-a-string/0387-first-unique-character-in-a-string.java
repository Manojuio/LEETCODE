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
       
     for(int i = 0;i<n;i++){
        char ch = s.charAt(i);
        if(mp.get(ch)==1){
            return i;
        }
     }
        return -1;
    }
}