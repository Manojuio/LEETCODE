class Solution {
    public boolean isNumber(String s) {
        int ei = -1;
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (c == 'e' || c == 'E') {
                if (ei != -1) {
                    return false;
                }
                ei = i;
            }
        }

        if (ei != -1) {
            String l = s.substring(0, ei);
            String r = s.substring(ei + 1);
            return (isInteger(l) || isDecimal(l)) && isInteger(r);
        }

        return isInteger(s) || isDecimal(s);
    }

    private boolean isInteger(String s) {

        if (s.isEmpty())
            return false;

        int i = 0;

        if (s.charAt(i) == '+' || s.charAt(i) == '-') {
            i++;
        }

        boolean seenDigit = false;
        while (i < s.length()) {
            char c = s.charAt(i);

            if (!Character.isDigit(c)) {
                return false;
            }
            seenDigit = true;
            i++;
        }

        return seenDigit;
    }

    private boolean isDecimal(String s) {

        if (s.isEmpty())
            return false;

        int i = 0;

        if (s.charAt(i) == '+' || s.charAt(i) == '-') {
            i++;
        }

        boolean seenDigit = false;
        boolean seenDot = false;

        while (i < s.length()) {
            char c = s.charAt(i);
            if (Character.isDigit(c)) {
                seenDigit = true;
            } else if (c == '.') {

                if (seenDot) {
                    return false;
                }
                seenDot = true;
            } else {

                return false;
            }
            i++;
        }

        return seenDigit && seenDot;
    }

}