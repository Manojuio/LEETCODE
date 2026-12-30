class Solution {
    public List<String> validStrings(int n) {
        List<String> res = new ArrayList<>();
        b(n, new StringBuilder(), res);
        return res;
    }

    public void b(int n, StringBuilder s, List<String> res) {
        if (s.length() == n) {

            res.add(s.toString());

            return;
        }
        if (s.length() == 0 || s.charAt(s.length() - 1) != '0') {
            s.append('0');
            b(n, s, res);
            s.deleteCharAt(s.length() - 1);
        }
        s.append('1');
        b(n, s, res);
        s.deleteCharAt(s.length() - 1);

    }
}