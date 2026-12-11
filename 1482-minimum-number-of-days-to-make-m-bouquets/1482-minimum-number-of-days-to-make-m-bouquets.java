class Solution {
    public int minDays(int[] bloomDay, int m, int k) {
   int start = Integer.MAX_VALUE;
int end = Integer.MIN_VALUE;

for (int day : bloomDay) {
    start = Math.min(start, day);
    end = Math.max(end, day);
}
        int ans=-1;
        while(start<=end){
            int mid=start+(end-start)/2;

            if(isValid(mid,bloomDay,m,k)){
                ans=mid;
                end=mid-1;
            }
            else{
                start=mid+1;
            }
        }
        
       return ans;
    }
    static boolean isValid(int mid,int[] bloomDay, int m, int k){
        int count=0;
        int bookey=0;

        for(int i=0;i<bloomDay.length;i++){
            if(bloomDay[i]<=mid){
                count++;
            
            if(count==k){
                bookey++;
                count=0;
            }
            }
            else{
                count=0;

            }
            
        }
        if(bookey>=m){
            return true;
        }
        return false;
    }
}