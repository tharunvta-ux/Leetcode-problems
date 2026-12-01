class Solution {
    public int[] findOrder(int V, int[][] g) {
    
        List<List<Integer>>l=new ArrayList<>();
        int n=g.length;
        for(int i=0;i<V;i++)
        {
            l.add(new ArrayList<>());
        }
        for(int i=0;i<n;i++)
        {
            l.get(g[i][0]).add(g[i][1]);
        }
      
        int []topo=new int[V];
        int []indegree=new int[V];
        Queue<Integer>q=new LinkedList<>();
        for(int i=0;i<V;i++)
        {
            for(int num:l.get(i))
            {
                indegree[num]=indegree[num]+1;
            }
        }
        int count=0;
        int k=0;
        for(int i=0;i<V;i++)
        {
            if(indegree[i]==0)
            {
                q.add(i);
            }
        }
            while(!q.isEmpty())
            {
                int node=q.poll();
                count++;
                topo[k++]=node;
                for(int num:l.get(node))
                {
                    indegree[num]--;
                    if(indegree[num]==0)
                    {
                        q.add(num);
                    }
                }
            }
           int []result =new int[V];
        if(count==V)
        {
           int j=0;
           for(int i=V-1;i>=0;i--)
           {
            result[j++]=topo[i];
           }
           return result;
        }
        
           return new int [0];
        
    }
}
 