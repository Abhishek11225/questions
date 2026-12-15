// class Solution {
//     public int numSubarraysWithSum(int[] nums, int goal) {
//       return atmost(nums,goal)-atmost(nums,goal-1);
//     }
//     static int atmost(int[]nums,int goal){
//         if (goal < 0) return 0;
//           int i=0;
//         int j=0;
//         int sum=0;
//         int count=0;

//         while(j<nums.length){

//             sum+=nums[j];

//             while(sum>goal){
               
//                     sum-=nums[i];
//                     i++;
                
//             }
//  count+=j-i+1;
//             j++;
           

//         }
//         return count;
//     }
// }

// BRUTE FORCE BY CALCULATING ALL SUBARRAY

// class Solution {
//     public int numSubarraysWithSum(int[] nums, int goal) {
//         int count=0;
        
//         for(int i=0;i<nums.length;i++){
          
//             for(int j=i;j<nums.length;j++){
//                   int sum=0;
//                 for(int k=i;k<=j;k++){

//                     sum+=nums[k];
                    

//                 }
//                 if(sum==goal){
//                         count++;
//                     }
//             }
//         }
//         return count;
//     }
// }


class Solution {
    public int numSubarraysWithSum(int[] nums, int goal) {
        HashMap<Integer,Integer>map=new HashMap<>();
        int count=0;
        int sum=0;
        int op=0;
        map.put(0,1);

        for(int i=0;i<nums.length;i++){

            sum+=nums[i];
            op=sum-goal;

            if(map.containsKey(op)){
                count+=map.get(op);
            }
            map.put(sum,map.getOrDefault(sum,0)+1);

        }
        return count;
    }
}

