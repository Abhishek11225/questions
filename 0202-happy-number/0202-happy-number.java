class Solution {
    public boolean isHappy(int n) {
        // agar brak krte krte 1 aa gya toh treu else false
        // agar cycle aa rha h toh false;

        HashSet<Integer>set=new HashSet<>();

        while(n!=1){

            if(set.contains(n)){
                return false;
            }
            set.add(n);
            int sum=0;

            while(n>0){
                int last=n%10;
                int lastsq=last*last;
                sum+=lastsq;
                n=n/10;
            }
            n=sum;
        }
        
        return true;

        
    }
}