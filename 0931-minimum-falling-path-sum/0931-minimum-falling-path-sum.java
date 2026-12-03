class Solution {
    public int minFallingPathSum(int[][] m) {
        int r=m.length;
        int[][]dp=new int[r][r];
        for(int i=0;i<r;i++)
        {
            dp[0][i]=m[0][i];
        }

        for(int i=1;i<r;i++)
        {
            for(int j=0;j<r;j++)
            {
                if(j==0)
                {
                    dp[i][j]=m[i][j]+Math.min(dp[i-1][j],dp[i-1][j+1]);
                }
                else if(j==r-1)
                {
                    dp[i][j]=m[i][j]+Math.min(dp[i-1][j],dp[i-1][j-1]);
                }
                else
                {
                    dp[i][j]=m[i][j]+Math.min(Math.min(dp[i-1][j],dp[i-1][j-1]),dp[i-1][j+1]);
                }
            }
        }
        int ans=Integer.MAX_VALUE;
        for(int i=0;i<r;i++)
        {
            if(dp[r-1][i]<ans)
            {
                ans=dp[r-1][i];
            }
        }
        return ans;
    }
}