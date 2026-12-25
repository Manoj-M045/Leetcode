class Solution {
    public int addDigits(int num) {
        int digit;
        while(num>9){
            int sum=0;
            while(num>0){
                digit=num%10;
                sum=sum+digit;
                num=num/10;
            }
            if(sum==0){
                return 0;
            }
            else{
                num=sum;
            }
        }
        return num;
        
    }
}