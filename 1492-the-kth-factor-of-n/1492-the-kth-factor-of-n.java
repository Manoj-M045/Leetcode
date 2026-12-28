class Solution {
    public int kthFactor(int n, int k) {
        int x;
        ArrayList<Integer>factor=new ArrayList<>();
        for(int i=1;i<=n;i++){
            if(n%i==0){
                factor.add(i);
            }
        }
        if(factor.size()<k){
            return -1;
        }
        else{
            x=factor.get(k-1);
            return x;
        }

    }
}