class Solution {
    public boolean find132pattern(int[] nums) {
        // last se traverse kro kyu ki last wla bada hona chiaye patten k hisab se
        // jo bhi element last m h uske sabse bada man rhe h
        // jaise ki [3,1,4,2] stack empy h toh 2 abhi sabe larget value h 
        // ab agar nums of i matlab 4 bada h 2 se toh 2 ko store kro aur pop ko aur ckeck kro ki kya ab agla nums of i chota h 2 se agar h tojh wo valid 132 pattern h 

        // 132 matabl ko ljo b=j h wo sabse bada ko k h wo usse chota and i h abse chota h toh 
        // stack m last element dalo wo man lo k h a=then agar use agla elemnt usee bada h toh k ko kro kr lo pop kr ke 
        // aur chek kro ki agala nums of i usse cha h agar h toh true else false;

        Deque<Integer>st=new ArrayDeque<>();
       
int store =Integer.MIN_VALUE;
        for(int i=nums.length-1;i>=0;i--){
            while(!st.isEmpty()&&nums[i]>st.peek()){
                store=st.pop();
            }
            if(nums[i]<store){
                return true;
            }
            st.push(nums[i]);
        }
        return false;
    }
}