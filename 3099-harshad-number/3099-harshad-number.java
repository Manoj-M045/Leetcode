class Solution {
    public int sumOfTheDigitsOfHarshadNumber(int x) {
        int sum=0;
        int digit;
        int copy=x;
        while(copy>0){
            digit=copy%10;
            sum=sum+digit;
            copy=copy/10;
        }
        if(x%sum==0){
            return sum;
        }
        else{
            return -1;
        }
    }
}