class Solution{
    int m,n;
    int [][]visit;
    int []ax={+1,0,-1,0};
    int []ay={0,+1,0,-1};
    public void dfs(int r,int c,char[][]g)
    {
        visit[r][c]=1;
        for(int i=0;i<4;i++)
        {
            int nrow=r+ax[i];
            int ncol=c+ay[i];
            if(nrow>=0 && ncol>=0 && nrow<m && ncol<n && g[nrow][ncol]=='1' && visit[nrow][ncol]==0)
            {
                dfs(nrow,ncol,g);
            }
        }
    }
    public int numIslands(char[][] grid) {
        int count=0;
         m=grid.length;
         n=grid[0].length;
         visit=new int [m][n];
        for(int i=0;i<m;i++)
        {
            for(int j=0;j<n;j++)
            {
                if(grid[i][j]=='1' && visit[i][j]==0)
                {
                    count++;
                    dfs(i,j,grid);
                }
            }
        }
            return count;
    }

}