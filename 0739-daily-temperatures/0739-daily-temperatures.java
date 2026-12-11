class Solution {
    public int[] dailyTemperatures(int[] nums) {
        int ans[]=new int[nums.length];
        Deque<Integer>st=new ArrayDeque<>();

        for(int i=0;i<nums.length;i++){
            while(!st.isEmpty()&&nums[i]>nums[st.peek()]){
                int diff=st.pop();
                ans[diff]=i-diff;
              
            }
            st.push(i);
        }
        return ans;
    }
}