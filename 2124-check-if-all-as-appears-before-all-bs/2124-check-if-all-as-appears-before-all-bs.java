class Solution {
    public boolean checkString(String s) {
   
        int j=0;
        for(int i=0;i<s.length();i++)
        {
            if(s.charAt(i)=='b')
            {
                j=i;
                break;
            }
        }
        while(j<s.length()-1)
        {
            if(s.charAt(j)!=s.charAt(j+1))
            {
                return false;
            }
            j++;
        }
        return true;
    }
}