class Solution {
    public int countDigits(int num) {
        int copy=num;
        int digit;
        int count=0;
        while(copy>0){
            digit=copy%10;
            if(num%digit==0){
                count++;
            }
            copy/=10;
        }
        return count;
        
    }
}