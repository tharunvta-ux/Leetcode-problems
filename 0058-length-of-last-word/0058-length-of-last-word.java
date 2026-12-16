class Solution {
    public int lengthOfLastWord(String s) {
        String []sp=s.split(" ");
        int n=sp.length;
        String result=sp[n-1];
    
        return result.length();
    }
}