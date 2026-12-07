class Solution {

    public int minimumBuckets(String s) {
        int n = s.length();
        if (n == 1 && s.charAt(0) == 'H')
            return -1;
        if (n == 1 && s.charAt(0) == '.')
            return 0;
        if (n >= 2) {
            if (s.charAt(0) == 'H' && s.charAt(1) == 'H') {
                return -1;
            }
            if (s.charAt(n - 1) == 'H' && s.charAt(n - 2) == 'H') {
                return -1;
            }
        }
        for (int i = 1; i < n - 1; i++) {
            if (s.charAt(i) == 'H') {
                if (s.charAt(i - 1) == 'H' && s.charAt(i + 1) == 'H') {
                    return -1;
                }
            }
        }
        int cnt =0 ;
        boolean [] ans = new  boolean [n];
        for(int i = 0;i<n;i++){
            if(s.charAt(i)=='.'){
                ans[i]= false;
            }
        }
        for(int i= 0;i<n;i++){
            if(s.charAt(i)=='.'){
                continue;
            }
            if(i>0 && ans[i-1]){
                continue;
            }
            if(i+1<n && s.charAt(i+1)=='.'){
                ans[i+1]=true;
                cnt++;
            }
            else if (i - 1 >= 0 && s.charAt(i - 1) == '.') {
                ans[i - 1] = true;
                cnt++;
            }
            else {
                return -1;
            }
        }
        return cnt;

    }
}