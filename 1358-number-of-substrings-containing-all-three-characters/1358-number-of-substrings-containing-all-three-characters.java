class Solution {
    public int numberOfSubstrings(String s) {
        HashMap<Character,Integer>map=new HashMap<>();
        char ch[]=s.toCharArray();
        int j=0;
        int count=0;

        for(int i=0;i<ch.length;i++){
            map.put(ch[i],map.getOrDefault(ch[i],0)+1);

            while(map.size()==3){
                count+=ch.length-i;
                 map.put(ch[j],map.getOrDefault(ch[j],0)-1);
                 if(map.get(ch[j])==0){
                    map.remove(ch[j]);
                 }
                 j++;
            }
        }
        return count;
    }
}