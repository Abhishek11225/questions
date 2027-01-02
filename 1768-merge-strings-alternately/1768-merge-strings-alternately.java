class Solution {
    public String mergeAlternately(String word1, String word2) {
        char ch[]=word1.toCharArray();
        char ch1[]=word2.toCharArray();

        int i=0;int j=0;
        StringBuilder sb=new StringBuilder();

        while(i<ch.length&&j<ch1.length){
            sb.append(ch[i]);
            i++;
            sb.append(ch1[j]);
            j++;
        }
        while(j<ch1.length){
            sb.append(ch1[j]);
            j++;
        }
        while(i<ch.length){
            sb.append(ch[i]);
            i++;

        }
        return sb.toString();
    }
}