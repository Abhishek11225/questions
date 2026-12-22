class Solution {
    public int findLHS(int[] nums) {
    HashMap<Integer,Integer>map=new HashMap<>();
    int max=0;

        for(int op:nums){
map.put(op,map.getOrDefault(op,0)+1);
        }
        for(int op:map.keySet()){
            if(map.containsKey(op+1)){
                int sum=map.get(op)+map.get(op+1);
                max=Math.max(max,sum);
            }
        }
        return max;
    }
}