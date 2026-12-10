class Solution {
    public boolean checkString(String s) {
   
        int j=0;
        boolean found=false;
        for(int i=0;i<s.length();i++)
        {
            if(found==false &&s.charAt(i)=='b')
            {
                j=i;
                found=true;
            }
        
            if(s.charAt(i)=='a' && found==true)
            {
                return false;
            }
        }
        return true;
        
    }
}