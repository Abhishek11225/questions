class Solution {
    public int equalSubstring(String s, String t, int maxCost) {
        

int i=0;
int j=0;
int max=0;
int op=0;


while(j<s.length()){
    
    op+=Math.abs(s.charAt(j)-t.charAt(j));
   
 
    while(op>maxCost){
      op-=Math.abs(s.charAt(i)-t.charAt(i));
        i++;
    }
max=Math.max(max,j-i+1);
    j++;
    
}
return max;




    }
}