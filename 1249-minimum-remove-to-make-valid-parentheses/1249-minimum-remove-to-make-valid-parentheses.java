class Solution {
    public String minRemoveToMakeValid(String s) {
        ArrayDeque<Integer>st=new ArrayDeque<>();
        char ch[]=s.toCharArray();

        for(int i=0;i<s.length();i++){
           
            if(ch[i]=='('){
                st.push(i);
            }
            else{
                if(st.isEmpty()&&ch[i]==')'){
                   ch[i]='*';
                }
                if(!st.isEmpty()&&ch[i]==')'&&ch[st.peek()]=='('){
                    st.pop();
                }

            }
        }
        while(!st.isEmpty()){
            int op=st.pop();
            ch[op]='*';
        }
        StringBuilder sb=new StringBuilder();
        for(int i=0;i<ch.length;i++){
            if(ch[i]!='*'){
                sb.append(ch[i]);
            }
        }
return sb.toString();
    }
}