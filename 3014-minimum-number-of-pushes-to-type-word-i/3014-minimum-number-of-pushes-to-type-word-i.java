class Solution {
    public int minimumPushes(String word) {
        int n=word.length();
        if(n<=8)
        {
            return n;
        }
             if(n<=16)
            {
                n=n-8;
                 return 8+(n*2);
                
            }
            if(n<=24)
            {
                n=n-16;
                return 24+(n*3); 
            }

             if(n<=26)
            {
                n=n-24;
                return 48+(n*4);    
            }
return 0;
    }
}