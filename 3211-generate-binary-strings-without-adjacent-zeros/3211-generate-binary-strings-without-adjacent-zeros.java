class Solution {
    public List<String> validStrings(int n) {
        List<String>res = new ArrayList<>();
        b(n,new StringBuilder(),res);
        return res;
    }
    public void b(int n,StringBuilder s,List<String>res){
        if(s.length()==n){
            boolean is = true;
            for(int i = 1;i<n;i++){
                if(s.charAt(i)=='0'&& s.charAt(i-1)=='0'){
                    is =false;
                    break;
                }
            }
            if(is){
                res.add(s.toString());
            }
            return;
        }
        s.append('0');
        b(n,s,res);
        s.deleteCharAt(s.length()-1);
        s.append('1');
        b(n,s,res);
        s.deleteCharAt(s.length()-1);

    }
}