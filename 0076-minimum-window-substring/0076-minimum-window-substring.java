class Solution {
    public String minWindow(String s, String t) {
        HashMap<Character,Integer> d1 = new HashMap<>();
        for(int i = 0;i<t.length();i++){
            char ch  = t.charAt(i);
            if(d1.containsKey(ch)){
                d1.put(ch,d1.get(ch)+1);
            }
            else{
                d1.put(ch,1);
            }
        }
        int l ,st,m,req,form;
        req = d1.size();
        form = 0;
        l = 0;
        st = 0;
        m = Integer.MAX_VALUE;
        HashMap<Character,Integer> d2 = new HashMap<>();
        for(int r= 0;r<s.length();r++){
            char ch  = s.charAt(r);
            if(d2.containsKey(ch)){
                d2.put(ch,d2.get(ch)+1);
            }
            else{
                d2.put(ch,1);
            }
           
                if(d1.containsKey(ch)&&d1.get(ch).equals(d2.get(ch))){
                    form++;
                }
                 while(req==form){
                    int d  =r-l+1;
                    if(d<m){
                        m = d;
                        st = l;

                    }
                    char rc = s.charAt(l);
                    d2.put(rc,d2.get(rc)-1);
                    if(d1.containsKey(rc) && d1.get(rc)>d2.get(rc)){
                        form--;
                        
                    }
                    l++;
                 }
            
        }
        return m == Integer.MAX_VALUE ? "" : s.substring(st, st + m);
    }
}