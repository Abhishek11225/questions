class Solution {
    public List<Integer> findAnagrams(String s, String p) {
        ArrayList<Integer>ans=new ArrayList<>();
        HashMap<Character,Integer>map=new HashMap<>();
        HashMap<Character,Integer>map2=new HashMap<>();

        for(char ch:p.toCharArray()){
            map.put(ch,map.getOrDefault(ch,0)+1);
        }
        int k=p.length();
        int i=0;
        int j=0;

        while(j<s.length()){
            char ch=s.charAt(j);
            map2.put(ch,map2.getOrDefault(ch,0)+1);
            if(j-i+1==k){
                if(map2.equals(map)){
                    ans.add(i);
                }
                char op=s.charAt(i);

                map2.put(op,map2.getOrDefault(op,0)-1);

                if(map2.get(op)==0){
                    map2.remove(op);
                   
                }
                i++;
            }
            j++;

        }
        return ans;
    }
}