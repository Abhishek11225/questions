/**
 * // This is MountainArray's API interface.
 * // You should not implement it, or speculate about its implementation
 * interface MountainArray {
 *     public int get(int index) {}
 *     public int length() {}
 * }
 */
 
class Solution {
    public int findInMountainArray(int target, MountainArray MountainArray) {

        int n=MountainArray.length();
        
int start = 0;
int end = n - 1;

while(start < end) {

    int mid = start + (end - start) / 2;

    int a = MountainArray.get(mid);
    int b = MountainArray.get(mid + 1);

    if(a > b) {
        end=mid;
        
    }
    else {
        start=mid+1;
    }
}

int op=start;

        
        // ab i-1  jo h wo last element h jo ki peek h
        int min=Integer.MAX_VALUE;

    start=0;
         end=op;

        while(start<=end){
            int mid=start+(end-start)/2;
            int val = MountainArray.get(mid);

            if(val==target){
                min=Math.min(min,mid);
            }
            if(val<target){
                start=mid+1;
            }
            else{
                end=mid-1;
            }
        }

        int s=op+1;int e=n-1;

        while(s<=e){
            int m=s+(e-s)/2;
            int val = MountainArray.get(m);

            if(val==target){
                min=Math.min(min,m);

            }
            if(val<target){
               e=m-1;
            }
            else{
                s=m+1;
            }
        }
        return min==Integer.MAX_VALUE?-1:min;

    }
}