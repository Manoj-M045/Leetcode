class Solution {
    public void reverseString(char[] s) {
        char[]copy=new char[s.length];
        for(int i=0;i<s.length;i++){
            copy[i]=s[i];
        }
        int j=0;
        for(int i=copy.length-1;i>=0;i--){
            s[j]=copy[i];
            j++;
        }
    }
}