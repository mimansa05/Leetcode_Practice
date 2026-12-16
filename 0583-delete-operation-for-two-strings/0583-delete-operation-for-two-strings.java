class Solution {
    public int minDistance(String word1, String word2) {
        int n=word1.length();
        int m=word2.length();
        if(word1.equals(word2)) return 0;
        int dp[][]=new int[n+1][m+1];
        for(int x[]:dp)
        {
            Arrays.fill(x,-1);
        }
        int sub=solve(n-1,m-1,word1,word2,dp);
        return (n-sub)+(m-sub);
    }
    int solve(int i,int j,String s1,String s2,int dp[][])
    {
        if(i<0 || j<0) return 0;
        if(dp[i][j]!=-1) return dp[i][j];
        if(s1.charAt(i)==s2.charAt(j))
        {
            dp[i][j]=1+solve(i-1,j-1,s1,s2,dp);
        }
        else
        {
            dp[i][j]=Math.max(solve(i,j-1,s1,s2,dp), solve(i-1,j,s1,s2,dp));
        }
        return dp[i][j];
    }
}