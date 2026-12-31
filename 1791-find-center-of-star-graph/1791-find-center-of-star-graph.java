class Solution {
    public int findCenter(int[][] a) {
       
        Map<Integer,Integer>m=new HashMap<>();
        for(int i=0;i<a.length;i++)
        {
            m.put(a[i][0],m.getOrDefault(a[i][0],0)+1);
             m.put(a[i][1],m.getOrDefault(a[i][1],0)+1);
        }
        int max=0;
        for(int k:m.keySet())
        {
                if(m.get(k)>max)
                {
                    max=k;
                }
        }
        return max;
    }
}