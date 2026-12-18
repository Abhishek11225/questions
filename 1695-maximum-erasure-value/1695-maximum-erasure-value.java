class Solution {
    public int maximumUniqueSubarray(int[] nums) {
        HashSet<Integer>set=new HashSet<>();
        int j=0;
        int sum=0;
        int max=0;

        for(int i=0;i<nums.length;i++){

        sum+=nums[i];
        while(set.contains(nums[i])){
            sum-=nums[j];
            set.remove(nums[j]);
            j++;
        }
         max=Math.max(max,sum);
        set.add(nums[i]);
       

        }
        return max;
        
    }
}