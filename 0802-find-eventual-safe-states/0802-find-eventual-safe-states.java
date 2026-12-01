class Solution {
    int []visit;
    int []path;
    int []check;
    public boolean dfs(int node,int [][ ]g)
    {
        visit[node]=1;
        path[node]=1;
        for(int num:g[node])
        {
            if(visit[num]==0)
            {
                if(dfs(num,g))
                {
                    return true;
                }
            }
                else if(path[num]==1)
                {
                    return true;
                }
            
        }
            check[node]=1;
            path[node]=0;
            return false;
    }
    public List<Integer> eventualSafeNodes(int[][] g) {
        List<Integer>finals=new ArrayList<>();
        int n=g.length;
        visit=new int[n];
        path=new int[n];
        check=new int[n];
        for(int i=0;i<n;i++)
        {
            if(visit[i]==0)
            {
                dfs(i,g);
            }
        }
        for(int i=0;i<n;i++)
        {
            if(check[i]==1)
            {
                finals.add(i);
            }
        }
        return finals;
    }
}