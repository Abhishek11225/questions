class Solution {
    public int[] dailyTemperatures(int[] nums) {
        ArrayDeque<Integer>st=new ArrayDeque<>();
        int ans[]=new int[nums.length];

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