class Solution {
    public String resultingString(String s) {
        char ch[]=s.toCharArray();
        Deque<Character>st=new ArrayDeque<>();

        for(int i=0;i<ch.length;i++){
            if(!st.isEmpty()&&(Math.abs(ch[i]-st.peek())==1||(ch[i]=='a'&&st.peek()=='z')||(ch[i]=='z'&&st.peek()=='a'))){
                st.pop();
            }
  

            else{
                st.push(ch[i]);
            }
        }
        StringBuilder ans=new StringBuilder();
        for(char op:st){
            ans.append(op);
        }
        ans.reverse();
        return ans.toString();
    }
}