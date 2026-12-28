class Solution {
    public boolean isPerfectSquare(int num) {
        if(num==0 || num==1){
            return true;
        }
        else{
            long f=1;
            long l=num;
            long mid;
            while(f<=l){
                mid=(f+l)/2;
                if(mid*mid==num){
                    return true;
                }
                else if(mid*mid>num){
                    l=mid-1;
                }
                else{
                    f=mid+1;
                }
            }
            return false;
        }
    }
}