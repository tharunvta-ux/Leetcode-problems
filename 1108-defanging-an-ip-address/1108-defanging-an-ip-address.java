class Solution {
    public String defangIPaddr(String a) {

       a=a.replaceAll("\\.","[.]");
        return a;
    }
}