class Solution {
    public long findPermutationDifference(String s, String t) {
        HashMap<Character, List<Integer>> smp = new HashMap<>();
        HashMap<Character, List<Integer>> tmp = new HashMap<>();
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (!smp.containsKey(c)) {
                smp.put(c,new ArrayList<>() );
            } 
            smp.get(c).add(i);
                
            
            char ch = t.charAt(i);
            if (!tmp.containsKey(ch)) {
                tmp.put(ch,new ArrayList<>());
            } 
               tmp.get(ch).add(i);
        }
        long ans  = 0;
        for(char c:smp.keySet()){
            List<Integer> sl = smp.get(c);
              List<Integer> tl = tmp.get(c);
              for(int i= 0;i<sl.size();i++){
                ans+=Math.abs(sl.get(i)-tl.get(i));
              }
        }
        return ans;

    }
}