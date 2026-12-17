class Solution {
    public String r(String s,int l,int r){
        char[] c = s.toCharArray();
       while(l<r){
         char t = c[l];
         c[l]=c[r];
         c[r]=t;
         l++;
         r--;

       }
       return new String(c);
    }
    String ans = "";
    public String reverseWords(String s) {
        String[] sa = s.split(" ");
        StringBuilder ans = new StringBuilder();
        for (int i = 0; i < sa.length; i++) {
            ans.append(r(sa[i], 0, sa[i].length() - 1));
            if (i < sa.length - 1) {
                ans.append(" ");
            }
        }
        return ans.toString();
    }
   
}