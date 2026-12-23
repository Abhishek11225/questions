class Solution {
    public int minSpeedOnTime(int[] nums, double hour) {
        // this is thr qn of binary search on ans
        // humlog ko ba last wale value chor kr sab ciell value dena h Math.ciel() se
        // aur bs akhri wale do double se krna h sivude
        // Minimum Speed batana h to arrive on time
        // end 10 to the power 7 ish liye kyuki qn bol rha h
        int start=1;
        int end=10000000;
        int ans=-1;
        while(start<=end){
int mid=start+(end-start)/2;

if(isValid(mid,nums,hour)){
    ans=mid;
    end=mid-1;
}
else{
    start=mid+1;
}
        }
        return ans;
    }
    static boolean isValid(int mid,int[]nums,double hour){
        double count=0;

        for(int i=0;i<nums.length-1;i++){
            count+=Math.ceil((double)nums[i]/mid);
        }
        count+=(double)nums[nums.length-1]/mid;

        if(count<=hour){
            return true;
        }
        return false;
    }
}