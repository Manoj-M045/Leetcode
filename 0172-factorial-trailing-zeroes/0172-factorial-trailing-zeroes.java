class Solution {
    public int trailingZeroes(int n) {
        int count=0;
        int rem;
        while(n>0){
            rem=n/5;
            count=count+rem;
            n=rem;
        }
        return count;
    }
}