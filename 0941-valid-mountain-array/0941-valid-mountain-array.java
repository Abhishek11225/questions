class Solution {
    public boolean validMountainArray(int[] arr) {
        // i ko aage bdhao aur jab tak i>arr i+1 se aur jb wo rukega toh
        // arr i-1 uska peak hoga 
        // ab dusra while loop chek kro 
        // usse pehle edge case h agr pura inreasing hua tooh wo last tk chal jayega
        // ifi===1||i==arr.length then return false;
        // agar dusra ek element ko alredy peh=ak se ek aage h toh
        // if arr[i-1]>arr[i]
        // if(i==arr.length teh rue else false)

        int i=1;

        while(i<arr.length){
            if(arr[i]>arr[i-1]){
                i++;
            }
            else{
                break;
            }
        }
        if(i==1||i==arr.length){
            return false;
        }
        while(i<arr.length){
            if(arr[i-1]>arr[i]){
                i++;
            }
            else{
                return false;
            }
        }
        if(i==arr.length){
            return true;
        }
        return false;
        
    }
}