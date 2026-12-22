class Solution {
    public String[] findRestaurant(String[] list1, String[] list2) {
        HashMap<String,Integer>map=new HashMap<>();
        int min=Integer.MAX_VALUE;

        for(int i=0;i<list1.length;i++){
            map.put(list1[i],i);
        }
        ArrayList<String>ans=new ArrayList<>();

        for(int i=0;i<list2.length;i++){
            if(map.containsKey(list2[i])){
               if( map.get(list2[i])+i<min){
                min=map.get(list2[i])+i;
                ans.clear();
                ans.add(list2[i]);
               }
               else if(map.get(list2[i])+i==min){

                ans.add(list2[i]);

               }
            }
           

        }
       return ans.toArray(new String[0]);
    }
}