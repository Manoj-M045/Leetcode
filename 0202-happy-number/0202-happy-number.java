class Solution {
    public boolean isHappy(int n) {
        Set<Integer>seen=new HashSet<>();
        while(n!=1 && !seen.contains(n)){
            int sum=0;
            int digit;
            seen.add(n);
            while(n>0){
                digit=n%10;
                sum=sum+(digit*digit);
                n=n/10;
            }
            if(sum==1){
                return true;
            }
            else{
                n=sum;
            }
        }
        return n==1;
    }
}