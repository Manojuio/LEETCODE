class Solution {
    public String reorganizeString(String s) {
        int n = s.length();
        HashMap<Character,Integer> hm = new HashMap<>();
        for(int i = 0;i<s.length();i++){
            char ch = s.charAt(i);
            hm.put(ch,hm.getOrDefault(ch,0)+1);
        }
        char mc = ' ';
        int mf = 0;
        for(char c:hm.keySet()){
            int f = hm.get(c);
            if(f>mf){
                mf = f;
                mc = c;
            }
        }
        if(mf>(n+1)/2) return "";
        char [] res  =new char[n];
        int idx = 0;
        while(mf >0){
            res[idx] = mc;
            idx = idx+2;
            mf--;
        }
        hm.remove(mc);
        for(char c:hm.keySet()){
            int cnt = hm.get(c);
            while(cnt>0){
                if(idx>=n) idx =1;
                res[idx]=c;
                idx+=2;
                cnt--;
            }
        }
        return new String(res);
    }
}