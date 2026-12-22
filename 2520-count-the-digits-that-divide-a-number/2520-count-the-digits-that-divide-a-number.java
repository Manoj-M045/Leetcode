class Solution {
    public int countDigits(int num) {
        int count=0;
        int digit;
        int copy=num;
        while(copy>0){
            digit=copy%10;
            if(num%digit==0){
                count++;
            }
            copy=copy/10;
        }
        return count;
    }
}