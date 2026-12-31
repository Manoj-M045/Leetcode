class Solution {
    public String kthDistinct(String[] arr, int k) {
        HashMap<String,Integer>map=new HashMap<>();
        for(int i=0;i<arr.length;i++){
            if(map.containsKey(arr[i])){
                map.put(arr[i],map.get(arr[i])+1);
            }
            else{
                map.put(arr[i],1);
            }
        }
        ArrayList<String>lst=new ArrayList<>();
        for(int i=0;i<arr.length;i++){
            if(map.get(arr[i])==1){
                lst.add(arr[i]);
            }
        }
        if(lst.size()<k){
            return "";
        }
        else{
            return lst.get(k-1);
        }
    }
}