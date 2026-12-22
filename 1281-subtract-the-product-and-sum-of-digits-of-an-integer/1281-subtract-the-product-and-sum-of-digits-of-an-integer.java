class Solution {
    public int subtractProductAndSum(int n) {
        int copy=n;
        int sum=0;
        int product=1;
        int last;
        while(copy>0){
            last=copy%10;
            sum=sum+last;
            product=product*last;
            copy=copy/10;
        }
        return product-sum;
    }
}