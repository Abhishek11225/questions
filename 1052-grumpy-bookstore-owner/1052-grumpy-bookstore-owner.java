class Solution {
    public int maxSatisfied(int[] nums, int[] grumpy, int k) {
        // max 1 ko 0 bna skte h 

        int i=0;
        int j=0;
        int sum=0;
        int extra=0;
        int max=0;

        while(j<nums.length){
            if(grumpy[j]==0){
                sum+=nums[j];
            }
            else{
                extra+=nums[j];
            }
            while(j-i+1>k){
               
                if(grumpy[i]==1){
                    extra-=nums[i];
                    
                }
                i++;
            }
             max=Math.max(max,extra);
            j++;
        }

return sum+max;
    }
}