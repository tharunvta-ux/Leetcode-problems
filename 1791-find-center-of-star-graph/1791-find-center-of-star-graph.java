class Solution {
    public int findCenter(int[][] a) {
       
       int ab=a[0][0];
       int b=a[0][1];
       int c=a[1][0];
       int d=a[1][1];
       if(ab==c)
       {
        return ab;
       }
       if(ab==d)
       {
        return ab;
       }
       if(b==c)
       {
        return b;
       }
       return d;

    }
}