class Solution {
    public String multiply(String num1, String num2) {
        int mul1=0;
        int mul2=0;
        int arr[]= new int [num1.length()+num2.length()];
        for(int i=num1.length()-1;i>=0;i--){
            for(int j=num2.length()-1;j>=0;j--){
            int op=num1.charAt(i)-'0';
           

            int op2=num2.charAt(j)-'0';
            

                int sum = op * op2 + arr[i + j + 1];

                arr[i + j + 1] = sum % 10;
                arr[i + j] += sum / 10;
           

        }
        }
        StringBuilder ans=new StringBuilder();
        for(int i=0;i<arr.length;i++){
            if(ans.length()==0&&arr[i]==0){
                continue;
            }
            else{
                ans.append(arr[i]);
            }
        }
       

 return ans.length()==0?"0":ans.toString();

    
}
}