class Solution {
    public int minDays(int[] nums, int m, int k) {
        int start=Integer.MAX_VALUE;
        int end=Integer.MIN_VALUE;
        int ans=-1;

        for(int i=0;i<nums.length;i++){
            start=Math.min(start,nums[i]);
            end=Math.max(end,nums[i]);
        }
        while(start<=end){
            int mid=start+(end-start)/2;

            if(isvalid(mid,nums,k,m)){
                ans=mid;
                end=mid-1;
            }
            else{
                start=mid+1;
            }
            
        }
        return ans;
    }
    static boolean isvalid(int mid,int nums[],int k,int m){
        int count=0;
        int book=0;

        for(int i=0;i<nums.length;i++){
            if(nums[i]<=mid){
                count++;
            
            if(count==k){
                book++;
                count=0;

            }
            }
            else{
                count=0;
            }
            
        }
        if(book>=m){
            return true;
        }
        return false;
    }
}