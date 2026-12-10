class Solution {
    public boolean checkString(String s) {
   
        int j=0;
        boolean found=false;
        for(int i=0;i<s.length();i++)
        {
            if(s.charAt(i)=='b')
            {
                j=i;
                found=true;
            }
        
            if(i!=s.length()-1&&s.charAt(i)!=s.charAt(i+1) && found==true)
            {
                return false;
            }
        }
        return true;
        
    }
}