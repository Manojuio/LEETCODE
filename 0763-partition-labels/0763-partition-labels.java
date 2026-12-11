class Solution {
    public List<Integer> partitionLabels(String s) {
        int[] li = new int[26];
        int n= s.length();
        for(int i = 0;i<n;i++){
            li[s.charAt(i)-'a']=i;
        }
        List<Integer> res = new ArrayList<>();
        int st = 0;
        int end = 0;
        for(int i = 0;i<n;i++){
            end = Math.max(end,li[s.charAt(i)-'a']);
            if(i==end){
                res.add(end - st +1);
                st = i+1;
            }
        }
        return res;
    }
}