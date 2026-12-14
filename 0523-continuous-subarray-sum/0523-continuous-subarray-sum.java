// class Solution {
//     public boolean checkSubarraySum(int[] nums, int k) {
        
//         int sum=0;
        
//         int p=2;
//         int op=0;
//         boolean l=false;

// for(int i=0;i<nums.length;i++){
//     op+=nums[i];
//     if(op%k==0&&i>=1){
//         l=true;
//     return true;
// }

// }

// if(l!=true){
//         for(int i=0;i<p;i++){
//             sum+=nums[i];
//         }
//         if(sum%k==0){
//             return true;
//         }
//         for(int i=p;i<nums.length;i++){
//            sum-=nums[Math.abs(p-i)];
//             sum+=nums[i];
            
//             if(sum%k==0){
//                 return true;
//             }
//         }
// }
//         return false;
        
//     }
// }

// class Solution {
//     public boolean checkSubarraySum(int[] nums, int k) {
// for(int i=0;i<nums.length;i++){
//     int sum=nums[i];

//     for(int j=i+1;j<nums.length;j++){
// sum+=nums[j];
// if(sum%k==0){
//     return true;
// }

//     }
// }
// return false;

//     }
// }


class Solution {
    public boolean checkSubarraySum(int[] nums, int k) {
        int sum=0;
        HashMap<Integer,Integer>map=new HashMap<>();
        map.put(0,-1);
        for(int i=0;i<nums.length;i++){
            sum+=nums[i];
            int rem=sum%k;

            if(map.containsKey(rem)){
                if(i-map.get(rem)>=2){
                    return true;
                }

            }
            else{
            map.put(rem,i);
            }
        }
        return false;
    }
}