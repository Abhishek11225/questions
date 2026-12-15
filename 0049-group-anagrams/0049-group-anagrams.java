class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        // Approacj
        // Make hashmapa nd pur string ans list<string>> 
        // traverse the array
        // then convert to char array then sort it 
        // return the sorted value as string
        // map.putifabsent (key,new arralist<>())
        // map.get(key).add(word)
        // retutn new arraylis<>(map.values())

      HashMap<String,List<String>>map=new HashMap<>();

      for(int i=0;i<strs.length;i++){
        char ch[]=strs[i].toCharArray();
        Arrays.sort(ch);
        String key=new String(ch);

        map.putIfAbsent(key,new ArrayList<>());
        map.get(key).add(strs[i]);
      }
      return new ArrayList<>(map.values());
    }
}