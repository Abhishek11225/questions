class Solution {
    public int[] productExceptSelf(int[] nums) {
        // O(n)

// brute f
//         int[] ans=new int[nums.length];
      

//         for(int i=0;i<nums.length;i++){
//             int mult=1;
//             for( int j=0;j<nums.length;j++){

//                 if(i!=j){
//                     mult*=nums[j];
                  
//                 }
                
                
//             }
//               ans[i]=mult;
         
//         }

// return ans;
int n=nums.length;
    int ans[]=new int[n];
    ans[0]=1;

    for(int i=1;i<n;i++){
        ans[i]=ans[i-1]*nums[i-1];
    }

    int rightp=1;
    for(int i=n-1;i>=0;i--){
        ans[i]=ans[i]*rightp;

        rightp=rightp*nums[i];
    }
    return ans;

    }
}