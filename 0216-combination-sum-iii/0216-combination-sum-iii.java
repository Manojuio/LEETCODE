class Solution {
    List<List<Integer>>  ans ;
    public List<List<Integer>> combinationSum3(int k, int n) {
        ans = new ArrayList<>();
        f(1,k,n,0,new ArrayList<>());
        return ans;
    }
    public void f(int i,int k ,int n,int cs,List<Integer> c){
        if(c.size() == k){
           if(cs==n){
            ans.add(new ArrayList<>(c));
           }
           return;
        }
        for(int j = i;j<=9;j++){
            if(cs+j>n){
                break;
            }
            c.add(j);
            f(j+1,k,n,cs+j,c);
            c.remove(c.size()-1);
        }

    }
    
}