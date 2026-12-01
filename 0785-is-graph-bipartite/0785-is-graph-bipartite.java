class Solution {
    int visit[];
    public boolean dfs(int node,int [][]g,int color)
    {
        visit[node]=color;
        for(int num:g[node])
        {
            if(visit[num]==-1)
            {
                if(!dfs(num,g,1-color))
                {
                    return false;
                }
            }
            else if(visit[num]==visit[node])
            {
                return false;
            }
        }
        return true;
    }

    public boolean isBipartite(int[][] g) {
        int n=g.length;
        visit=new int[n];
        Arrays.fill(visit,-1);
        for(int i=0;i<n;i++)
        {
            if(visit[i]==-1)
            {
                if(!dfs(i, g,0))
                {
                    return false;
                }
            }
        }    
        return true;    
    }
}