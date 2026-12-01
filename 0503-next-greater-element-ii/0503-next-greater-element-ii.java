class Solution {
    public int[] nextGreaterElements(int[] nums) {
        Deque<Integer>st=new ArrayDeque<>();
         int n=nums.length;
        int ans[]=new int[n];
       
        for(int i=2*n;i>=0;i--){
            int index=i%n;
            while(!st.isEmpty()&&st.peek()<=nums[index]){
                st.pop();
            }
            if(st.isEmpty()){
                ans[index]=-1;  
                          }
                          else{
            ans[index]=st.peek();
        }
        st.push(nums[index]);
        }

        // int op[]=new int[n];
        // for( int j=0;j<op.length;j++){
        //     op[j]=ans[j];
        // }
         


        
       
        return ans;
    }
}