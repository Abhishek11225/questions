class Solution {
    public List<Integer> majorityElement(int[] nums) {
        int n=nums.length;
        int k=n/3;
        ArrayList<Integer>ans=new ArrayList<>();
        HashMap<Integer,Integer>map=new HashMap<>();

        for(int op:nums){
            map.put(op,map.getOrDefault(op,0)+1);
        }
        for(int i=0;i<nums.length;i++){
            if(map.get(nums[i])>k){
                ans.add(nums[i]);
            }
        }
        HashSet<Integer>set=new HashSet<>();

        for(int i=0;i<ans.size();i++){
            set.add(ans.get(i));
        }
        ArrayList<Integer>res=new ArrayList<>();
        for(int op:set){
            res.add(op);
        }
        return res;
    }
}