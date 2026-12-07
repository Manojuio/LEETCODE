class Solution {

    public int minimumBuckets(String s) {
        int n = s.length();
       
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