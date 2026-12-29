class Solution {
    public int differenceOfSums(int n, int m) {
        ArrayList<Integer>diff=new ArrayList<>();
        for(int i=1;i<=n;i++){
            diff.add(i);
        }
        int sum1=0,sum2=0;
        for(int i=0;i<diff.size();i++){
            if(diff.get(i)%m!=0){
                sum1=sum1+diff.get(i);
            }
            else{
                sum2=sum2+diff.get(i);
            }
        }
        return sum1-sum2;
    }
}