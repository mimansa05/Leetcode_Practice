class Solution {
    public int longestCommonSubsequence(String text1, String text2) {
        int n1=text1.length();
        int n2=text2.length();
        int dp[][]=new int[n1+1][n2+1];
        for(int i=0;i<=n1;i++)
        {
            dp[i][0]=0;
        }
        for(int j=0;j<=n2;j++)
        {
            dp[0][j]=0;
        }
        for(int i=1;i<=n1;i++)
        {
            for(int j=1;j<=n2;j++)
            {
                if(text1.charAt(i-1)==text2.charAt(j-1))
                 {
                     dp[i][j]=1+dp[i-1][j-1];
                 }
                else dp[i][j]=Math.max(dp[i][j-1],dp[i-1][j]);
            }
        }
        return dp[n1][n2];
    }
}

   /**  for(int x[]:dp)
        {
            Arrays.fill(x,-1);
        }
        return solve(n1-1,n2-1,text1,text2,dp);
    int solve(int ind1,int ind2,String a,String b,int dp[][])
    {
        if(ind1<0 || ind2<0) return 0;
        if(dp[ind1][ind2]!=-1) return dp[ind1][ind2];
        if(a.charAt(ind1)==b.charAt(ind2))
        {
            return 1+solve(ind1-1,ind2-1,a,b,dp);
        }
        return dp[ind1][ind2]=Math.max(solve(ind1,ind2-1,a,b,dp),solve(ind1-1,ind2,a,b,dp));
    }
}
*/