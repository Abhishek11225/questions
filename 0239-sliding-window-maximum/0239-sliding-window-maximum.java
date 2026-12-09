class Solution {
    public int[] maxSlidingWindow(int[] nums, int k) {
        // n-k+1
        int n=nums.length;
        int ans[]=new int [n-k+1];
        int index=0;
        Deque<Integer>q=new ArrayDeque<>();

        for(int i=0;i<k;i++){

            while(!q.isEmpty()&&nums[i]>nums[q.peekLast()]){
                q.pollLast();
            }
            q.offerLast(i);
        }
        ans[index]=nums[q.peekFirst()];
        index++;

        for(int i=k;i<nums.length;i++){
            while(!q.isEmpty()&&i-k>=q.peekFirst()){
                q.pollFirst();
            }
              while(!q.isEmpty()&&nums[i]>nums[q.peekLast()]){
                q.pollLast();
            }
            q.offerLast(i);
             ans[index]=nums[q.peekFirst()];
        index++;

        }
        return ans;
        
    }
}