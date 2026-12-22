class Solution {
    public boolean isPalindrome(int x) {
        int copy,rev;
        copy=x;
        rev=0;
        while(copy>0){
            rev=(rev*10)+copy%10;
            copy=copy/10;
        }
        return rev==x;
    }
}