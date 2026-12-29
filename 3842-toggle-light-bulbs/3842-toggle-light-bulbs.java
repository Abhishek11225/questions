class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
       HashMap<Integer,Integer>map=new HashMap<>();
        ArrayList<Integer>ans=new ArrayList<>();
        ArrayList<Integer>res=new ArrayList<>();
 
 for(int i=0;i<bulbs.size();i++){
    map.put(bulbs.get(i),map.getOrDefault(bulbs.get(i),0)+1);
 }
  for(int i=0;i<bulbs.size();i++){
    if(map.get(bulbs.get(i))%2!=0){
        ans.add(bulbs.get(i));
    }
  }
  HashSet<Integer>set=new HashSet<>();
   for(int i=0;i<ans.size();i++){
    set.add(ans.get(i));
   }
   for(int op:set){
    res.add(op);
   }


Collections.sort(res);

return res;

    }
}