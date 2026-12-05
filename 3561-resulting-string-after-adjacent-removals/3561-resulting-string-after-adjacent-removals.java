class Solution {
    public String resultingString(String s) {
        
        if(s.length()==1) return s;
        StringBuilder str = new StringBuilder(s);
        int i = 0;
        Deque<Character> st = new ArrayDeque();
        st.push(str.charAt(0));
        i++;
        while(i<str.length()){
            char c = str.charAt(i);
            if(!st.isEmpty()){
               char t = st.peek();
               if((t+1==c || t-1 == c || t+25 ==c|| t-25==c)){
                st.pop();
               }
               else{
                st.push(c);
               }
            }
            else{
                st.push(c);
            }
            i++;
            
           
        }
        StringBuilder ans = new StringBuilder();
        while(!st.isEmpty()){
            ans.append(st.pop());
        }
        return ans.reverse().toString();
    }
}