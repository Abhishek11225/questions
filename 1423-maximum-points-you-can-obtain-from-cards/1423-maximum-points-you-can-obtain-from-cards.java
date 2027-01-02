class Solution {
    public int maxScore(int[] nums, int k) {
        int lsum=0;
        int rsum=0;
        // int ts=0;
        int max=0;

        for(int i=0;i<k;i++){
            lsum+=nums[i];
        }
        int right=nums.length-1;
        int ts=lsum;
        max=Math.max(max,ts);
        for(int i=k-1;i>=0;i--){
            ts-=nums[i];
            rsum+=nums[right];
            ts=ts+rsum;
            rsum=0;
             right--;
            max=Math.max(max,ts);
           
            
        }
        return max;
    }
}