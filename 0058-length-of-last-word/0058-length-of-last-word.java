class Solution {
    public int lengthOfLastWord(String s) {
        String[] words=s.trim().split("\\s+");
        String x=words[words.length-1];
        return x.length();
    }
}