class Solution {
    int r,c;
    int[][]visit;
    int []ax={+1,0,-1,0};
    int []ay={0,+1,0,-1};
    public void solve(char[][] board) {

        r=board.length;
        c=board[0].length;
        visit=new int[r][c];
        // for(int i=0;i<r;i++)
        // {
        //     //right corner
        //     if(board[i][c-1]=='O' && visit[i][c-1]==0)
        //     {
        //         dfs(i,c-1,board);
        //     }
        //     //left corner
        //      if(board[i][0]=='O' && visit[i][0]==0)
        //     {
        //         dfs(i,0,board);
        //     }
        // }
        //  for(int i=0;i<c;i++)
        // {
        //     //bottom
           
        //       if(board[r-1][i]=='O' && visit[r-1][i]==0)
        //     {
        //         dfs(r-1,i,board);
        //     }
        //     //top
        //       if(board[0][i]=='O' && visit[0][i]==0)
        //     {
        //     }

        // }
         for(int i=0;i<r;i++)
        {
            for(int j=0;j<c;j++)
            {

                if((i==0 || j==0 || i==r-1||j==c-1)&&(board[i][j]=='O' && visit[i][j]==0))
                {
                   
                 dfs(i,j,board);
                }
            }
        }
          for(int i=0;i<r;i++)
        {
            for(int j=0;j<c;j++)
            {
                if(board[i][j]=='O' && visit[i][j]!=1)
                {
                    board[i][j]='X';
                }
            }
        }
    
    }
    public void dfs(int row,int col,char [][] board)
    {
        visit[row][col]=1;
        for(int i=0;i<4;i++)
        {
            int nrow=row+ax[i];
            int ncol=col+ay[i];
            if(nrow>=0 && ncol>=0 && nrow<r && ncol<c && board[nrow][ncol]=='O' && visit[nrow][ncol]==0)
            {
                dfs(nrow,ncol,board);
            }
        }
    }


}