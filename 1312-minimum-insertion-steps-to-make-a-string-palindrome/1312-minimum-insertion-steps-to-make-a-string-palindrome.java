class Solution {
    public int minInsertions(String s) {
        //keep the longest palindromic postion intact
        //reverse and keep the non palindromic parts
        //number of insertions=len of string-longest palindromic string

        int n=s.length();
        String s2=new StringBuilder(s).reverse().toString();
        int dp[][]=new int[n+1][n+1];
        for(int x[]:dp)
        {
            Arrays.fill(x,-1);
        }
        int palin=solve(n-1,n-1,s,s2,dp);
        return n-palin;
    }
    int solve(int i,int j,String s1, String s2,int dp[][])
    {
        if(i<0 || j<0) return 0;
        if(dp[i][j]!=-1) return dp[i][j];
        if(s1.charAt(i) == s2.charAt(j))
        {
            dp[i][j]=1+solve(i-1,j-1,s1,s2,dp);
        }
        else
        {
            dp[i][j]=Math.max(solve(i-1,j,s1,s2,dp) , solve(i,j-1,s1,s2,dp));
        }
        return dp[i][j];
    }
}