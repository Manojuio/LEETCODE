class Solution {
    public List<Integer> findAnagrams(String s, String p) {
        HashMap<Character, Integer> mp = new HashMap<>();
        List<Integer> ls = new ArrayList<>();
        for (int i = 0; i < p.length(); i++) {
            mp.put(p.charAt(i), mp.getOrDefault(p.charAt(i), 0) + 1);
        }
        int l = 0;
        HashMap<Character, Integer> mpp = new HashMap<>();
        for (int r = 0; r < s.length(); r++) {
            mpp.put(s.charAt(r), mpp.getOrDefault(s.charAt(r), 0) + 1);
            if ((r - l + 1) == p.length()) {
                if (mp.equals(mpp)) {
                    ls.add(l);
                }
                    char rc = s.charAt(l);
                    mpp.put(rc, mpp.get(rc) - 1);
                    if (mpp.get(rc) == 0) {
                        mpp.remove(rc);
                    }
                    l++;

                
            }
        }
        return ls;
    }
}