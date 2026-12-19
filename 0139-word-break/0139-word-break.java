class Solution {

    public boolean wordBreak(String s, List<String> wordDict) {
       Boolean[]b = new Boolean[s.length()];
        return f(0, s, wordDict,b);
    }

    public boolean f(int i, String s, List<String> wordDict,Boolean[]b) {
        if (i == s.length())
            return true;
        if(b[i]!=null) return b[i];
        for (int j = 0; j < wordDict.size(); j++) {
            String w = wordDict.get(j);
            int t = i +w.length();
            if (t <= s.length() && s.substring(i, t).equals(w)) {
                if(f(t, s, wordDict,b)){
                    return b[i]=true;
                }
            } 
        }
        return b[i]= false;
    }
}