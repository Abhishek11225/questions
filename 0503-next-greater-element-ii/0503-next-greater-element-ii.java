class Solution {
    public int[] nextGreaterElements(int[] nums) {
        Deque<Integer>st=new ArrayDeque<>();
         int n=nums.length;
        int ans[]=new int[n*3];
       
        for(int i=2*n;i>=0;i--){
            int index=i%n;
            while(!st.isEmpty()&&st.peek()<=nums[index]){
                st.pop();
            }
            if(st.isEmpty()){
                ans[i]=-1;  
                          }
                          else{
            ans[i]=st.peek();
        }
        st.push(nums[index]);
        }

        int op[]=new int[n];
        for( int j=0;j<op.length;j++){
            op[j]=ans[j];
        }
         


        
       
        return op;
    }
}