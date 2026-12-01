class Solution {
    public boolean find132pattern(int[] nums) {
        // for(int i=0;i<nums.length;i++){
        //     for(int j=i;j<nums.length;j++){
        //         for(int k=j;k<nums.length;k++){

        //             if(i<j&&j<k&&nums[i] < nums[k]&&nums[k] < nums[j]){
        //                 return true;

        //             }
        //         }
        //     }
        // }
        // return false;
        int store=Integer.MIN_VALUE;;
        Deque<Integer>st=new ArrayDeque<>();
        for(int i=nums.length-1;i>=0;i--){
           

            while(!st.isEmpty()&&nums[i]>st.peek()){
                store=st.pop();
            }
             if(nums[i] < store){
                return true;
            }
            
            st.push(nums[i]);

        }
        return false;
    }
}