class Solution {
    public int peakIndexInMountainArray(int[] arr) {
        // int start=0;
        // int end=arr.length-1;

        // while(start<end){
        //     int mid=start+(end-start)/2;

        //     if(arr[mid]>arr[mid+1]){
        //         end=mid;
        //     }
        //     else{
        //         start=mid+1;
        //     }
        // }
        // return end;

        for(int i=1;i<arr.length;i++){

            if(arr[i-1]<arr[i]&&arr[i]>arr[i+1]&&i+1<arr.length){
                return i;
            }

        }
        return -1;
        
    }
}