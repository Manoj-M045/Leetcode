class Solution {
    public int mySqrt(int x) {
        long f=1;
        long l=x;
        long mid;
        while(f<=l){
            mid=(f+l)/2;
            if(mid*mid==x){
                return (int)mid;
            }
            else if(mid*mid>x){
                l=mid-1;
            }
            else{
                f=mid+1;
            }
        }
        return (int)l;
    }
}