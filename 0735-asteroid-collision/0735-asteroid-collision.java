
class Solution {
    public int[] asteroidCollision(int[] nums) {

        Deque<Integer> st = new ArrayDeque<>();

        for (int i = nums.length - 1; i >= 0; i--) {

            while (!st.isEmpty() && st.peek() < 0 && nums[i] > 0) {
                if (Math.abs(st.peek()) < nums[i]) {
                    st.pop();
                }
                else if (Math.abs(st.peek()) == nums[i]) {
                    st.pop();
                    nums[i] = 0;
                    break;
                }
                else if(st.peek()<0&&nums[i]>0) {
                     if (Math.abs(st.peek()) > nums[i]){
                    nums[i] = 0;
                    break;
                     }
                }
            }

            if (nums[i] != 0) {
                st.push(nums[i]);
            }
        }

        ArrayList<Integer> list = new ArrayList<>();

        while (!st.isEmpty()) {
            list.add(st.pop());
        }

        int[] ans = new int[list.size()];

        for (int i = 0; i < list.size(); i++) {
            ans[i] = list.get(i);
        }

        return ans;
    }
}
