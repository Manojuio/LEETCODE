class Solution {
    public int countValidStrings(int n, int k) {
        int m = 1000000007;
        long ans = 1;
        for(int i=1;i<=k;i++){
            ans =(ans * 26)%m;
        }
        for(int i = k+1;i<=n;i++){
            ans =(ans* 25)%m;
        }
        return (int)ans%m;
    }
}