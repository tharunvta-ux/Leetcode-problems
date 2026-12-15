class Solution {
    public String replaceDigits(String s) {
        String res = "";

        for(int i = 0; i < s.length(); i++) {
            char cha = s.charAt(i);

            if(cha >= 'a' && cha <= 'z') {
                res += cha;
            } else {
                int shift = cha - '0';
                char shifted = (char)(s.charAt(i - 1) + shift);
                res += shifted;
            }
        }

        return res;
    }
}