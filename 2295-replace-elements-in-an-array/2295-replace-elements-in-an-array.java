class Solution {
    public int[] arrayChange(int[] a, int[][] op) {
        Map<Integer,Integer>m=new HashMap<>();
        for(int i=0;i<a.length;i++)
        {
            m.put(a[i],i);
        }
        for(int i=0;i<op.length;i++)
        {
            int index=m.get(op[i][0]);
            a[index]=op[i][1];
            m.remove(op[i][0]);
            m.put(op[i][1],index);
        }
return a;
    }
}