class Solution {
    public int maxConsecutiveAnswers(String s, int k) {

//         char ch[]=s.toCharArray();
// // agar t zaza h toh f replace hoga
// // agar f zada h atoh t replace hoga
// int countT=0;
// int countF=0;
//         for(int i=0;i<ch.length;i++){
//             if(ch[i]=='T'){
//                 countT++;
//             }
//             else{
//                 countF++;
//             }
//         }
//         int max=0;

//         if(countT>countF){
//              int i=0;int j=0;
           
//              int count=0;

//              while(j<ch.length){
//                 if(ch[j]=='F'){
//                     count++;
//                 }
//                 while(count>k){
//                     if(ch[i]=='F'){
//                         count--;
//                     }
//                     i++;
//                 }
//                 max=Math.max(max,j-i+1);
//                 j++;

//              }
//         }
        
//                 else    if(countT<countF){
//              int p=0;int q=0;
             
//              int countt=0;

//              while(q<ch.length){
//                 if(ch[q]=='T'){
//                     countt++;
//                 }
//                 while(countt>k){
//                     if(ch[p]=='T'){
//                         countt--;
//                     }
//                     p++;
//                 }
//                 max=Math.max(max,q-p+1);
//                 q++;

//              }
//         }
//         else{
//             if(countT==countF){
//                 int i=0;int j=0;
           
//              int count=0;

//              while(j<ch.length){
//                 if(ch[j]=='T'){
//                     count++;
//                 }
//                 while(count>k){
//                     if(ch[i]=='T'){
//                         count--;
//                     }
//                     i++;
//                 }
//                 max=Math.max(max,j-i+1);
//                 j++;

//             }
//         }
//         }
//         return max;
        


                char ch[] = s.toCharArray();

        int countT = 0;
        int countF = 0;

        for (int i = 0; i < ch.length; i++) {
            if (ch[i] == 'T') {
                countT++;
            }
            else {
                countF++;
            }
        }
        int max=0;

        // if(countT>countF){
        //     max=Math.max(max,findmax(ch,k,'T'));
        //     max=Math.max(max,findmax(ch,k,'F'));
        // }
        // else if(countT<countF){
        //     max=Math.max(max,findmax(ch,k,'T'));
        //     max=Math.max(max,findmax(ch,k,'F'));
        // }
        // else{
        //     max=Math.max(max,findmax(ch,k,'T'));
        //     max=Math.max(max,findmax(ch,k,'F'));
        // }

        max=Math.max(max,findmax(ch,k,'T'));
            max=Math.max(max,findmax(ch,k,'F'));
        return max;
    }
    static int findmax(char[]ch,int k,char target){
        int i=0;int j=0;
        int max=0;
        int count=0;
        while(j<ch.length){
            if(ch[j]==target){
                count++;
            }
            while(count>k){
                if(ch[i]==target){
                    count--;
                }
                i++;
            }
            max=Math.max(max,j-i+1);
            j++;
        }
        return max;
    }
}